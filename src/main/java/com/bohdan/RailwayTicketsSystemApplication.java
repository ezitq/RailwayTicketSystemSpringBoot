package com.bohdan;

import com.bohdan.config.TariffProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.persistence.autoconfigure.EntityScan;

@SpringBootApplication
@EnableConfigurationProperties(value = TariffProperties.class)
@ConfigurationPropertiesScan
@EntityScan("com.bohdan.entity")
public class RailwayTicketsSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(RailwayTicketsSystemApplication.class, args);
    }

}
