package com.yolbulancelik.kantar;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class KantarServisiApplication {

    public static void main(String[] args) {
        SpringApplication.run(KantarServisiApplication.class, args);
    }

}
