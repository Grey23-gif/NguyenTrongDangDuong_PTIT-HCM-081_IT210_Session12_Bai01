package com.re.bt01;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Bt01Application {

    public static void main(String[] args) {
        SpringApplication.run(Bt01Application.class, args);
    }

    @Bean
    CommandLineRunner run() {
        return args -> {
            System.out.println("Hospital Web Service is ready on Embedded Tomcat!");
        };
    }

}
