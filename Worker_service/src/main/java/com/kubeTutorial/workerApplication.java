package com.kubeTutorial;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class workerApplication {
    public static void main(String[] args) {
        SpringApplication.run(workerApplication.class, args);
    }
}