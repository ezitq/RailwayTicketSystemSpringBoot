package com.bohdan.db;

import com.bohdan.config.TariffProperties;
import com.bohdan.entity.*;
import com.bohdan.repository.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Stream;

@Component
public class DatabaseSeeder implements CommandLineRunner {

    // Логер потрібен, щоб ми бачили в консолі, коли Seeder працює, а коли пропускає етап
    private static final Logger log = LoggerFactory.getLogger(DatabaseSeeder.class);

    private final RouteRepository routeRepository;
    private final StationRepository stationRepository;
    private final TrainRepository trainRepository;
    private final TariffProperties tariffProperties;
    private final RouteSegmentsRepository routeSegmentsRepository;
    private final SeatRepository seatRepository;


    public DatabaseSeeder(RouteRepository routeRepository,
                          StationRepository stationRepository,
                          TrainRepository trainRepository,
                          TariffProperties tariffProperties,
                          RouteSegmentsRepository routeSegmentsRepository, SeatRepository seatRepository) {
        this.routeRepository = routeRepository;
        this.stationRepository = stationRepository;
        this.trainRepository = trainRepository;
        this.tariffProperties = tariffProperties;
        this.routeSegmentsRepository = routeSegmentsRepository;
        this.seatRepository = seatRepository;
    }

    @Override
    @Transactional // Огортаємо все в транзакцію: якщо щось впаде, база не залишиться наполовину заповненою
    public void run(String... args) throws Exception {

        // 1. ЗАПОБІЖНИК (Ідемпотентність)
        // Якщо в базі вже є хоча б одна станція, вважаємо, що дані заповнені, і виходимо.
        if (stationRepository.count() > 0) {
            log.info("База даних Railway Tickets System вже містить дані. Seeder пропускає роботу.");
            return;
        }

        log.info("Починаємо генерацію тестових даних (Станції -> Поїзд -> Маршрут -> Сегменти)...");

        // 2. НЕЗАЛЕЖНІ СУТНОСТІ (Створюємо станції)
        // Станції ні на кого не посилаються, тому створюємо їх першими.
        Station kyiv = new Station();
        kyiv.setName("Київ-Пасажирський");

        Station fastiv = new Station();
        fastiv.setName("Фастів");

        Station koziatyn = new Station();
        koziatyn.setName("Козятин");

        // Зберігаємо всі станції одним батчем для швидкодії
        stationRepository.saveAll(List.of(kyiv, fastiv, koziatyn));

        // 3. ПОЇЗД
        Train train = new Train();
        // Припускаю, що у тебе є Enum ComfortType. Якщо ні - заміни на свій варіант.
        train.setType(ComfortType.COMFORT);
        train.setAmountOfSeats(200);

        trainRepository.save(train);

        // 4. МАРШРУТ (Залежить від поїзда)
        Route route = new Route();
        route.setName("Київ - Козятин");
        route.setTrain(train);
        route.setDayOfTheWeek(DayOfWeek.FRIDAY);
        routeRepository.save(route);


        AtomicInteger counter = new AtomicInteger(1);

        List<Seat> seats = Stream.generate(() ->
                new Seat(
                        counter.getAndIncrement(),
                        null,
                        train,
                        SeatType.REGULAR)).limit(train.getAmountOfSeats()).toList();

        seatRepository.saveAll(seats);

        // 5. МАГІЯ ФІНАНСІВ ТА СЕГМЕНТИ (Залежать від станцій та маршруту)

        // Дістаємо множник з properties.
        // ВАЖЛИВО: Завжди використовуй getOrDefault, щоб уникнути NullPointerException,
        // якщо хтось забуде додати конфіг для нового типу поїзда!
        BigDecimal multiplier = tariffProperties.multipliers().getOrDefault(train.getType(), BigDecimal.ONE);

        // -- Сегмент 1 (Київ -> Фастів) --
        int distanceToFastiv = 60;
        BigDecimal priceToFastiv = BigDecimal.valueOf(distanceToFastiv).multiply(multiplier);
        RouteSegment segment1 = new RouteSegment(
                route, kyiv, 1,
                LocalTime.of(9, 0), LocalTime.of(10, 0),
                priceToFastiv, distanceToFastiv
        );

        // -- Сегмент 2 (Фастів -> Козятин) --
        int distanceToKoziatyn = 90;
        BigDecimal priceToKoziatyn = BigDecimal.valueOf(distanceToKoziatyn).multiply(multiplier);
        RouteSegment segment2 = new RouteSegment(
                route, fastiv, 2,
                LocalTime.of(10, 5), LocalTime.of(11, 30),
                priceToKoziatyn, distanceToKoziatyn
        );

        // -- Сегмент 3 (Кінцева зупинка Козятин) --
        // Оскільки далі поїзд не йде, дистанція = 0, ціна = 0.
        RouteSegment segment3 = new RouteSegment(
                route, koziatyn, 3,
                LocalTime.of(11, 35), LocalTime.of(11, 35),
                BigDecimal.ZERO, 0
        );


        // Зберігаємо сегменти одним запитом
        routeSegmentsRepository.saveAll(List.of(segment1, segment2, segment3));

        log.info("Успіх! Тестові дані та тарифи згенеровано.");
    }
}