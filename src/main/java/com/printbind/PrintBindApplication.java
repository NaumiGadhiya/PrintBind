package com.printbind;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@EnableJpaAuditing
@EnableJpaRepositories(basePackages = "com.printbind.repository")
@SpringBootApplication
public class PrintBindApplication {

    public static void main(String[] args) {
        SpringApplication.run(PrintBindApplication.class, args);
    }
}
