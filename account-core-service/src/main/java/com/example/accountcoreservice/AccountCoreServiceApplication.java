package com.example.accountcoreservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class AccountCoreServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(AccountCoreServiceApplication.class, args);
    }

}
