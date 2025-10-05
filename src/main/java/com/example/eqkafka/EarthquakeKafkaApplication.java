package com.example.eqkafka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class EarthquakeKafkaApplication {
    public static void main(String[] args) {
        SpringApplication.run(EarthquakeKafkaApplication.class, args);
    }
}
