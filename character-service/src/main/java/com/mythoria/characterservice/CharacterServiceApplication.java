package com.mythoria.characterservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;


@SpringBootApplication
@EnableFeignClients
public class CharacterServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CharacterServiceApplication.class, args);
    }

}
