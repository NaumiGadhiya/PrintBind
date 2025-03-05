package com.printbind;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
@EnableScheduling // Enables scheduled tasks ( for notification setting status midnight daily)
public class PrintBindApplication {

    public static void main(String[] args) {
        SpringApplication.run(PrintBindApplication.class, args);
    }

}
