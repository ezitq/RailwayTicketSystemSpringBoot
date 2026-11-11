package com.bohdan.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "trains")
@Data
public class Train {

    private static Integer nextNumber = 1;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer number;

    @Column(name = "seats_amount")
    private Integer amountOfSeats;

    @OneToMany(mappedBy = "train", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Carriage> carriages = new ArrayList<>();

    @OneToOne(fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    @JoinColumn(name = "route_id", referencedColumnName = "id", unique = true)
    private Route route;

    public Train(){
        number = nextNumber;
        nextNumber++;
    }

    public void addCarriage(Carriage carriage) {
        carriages.add(carriage);
        carriage.setTrain(this);
    }

}