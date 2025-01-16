package com.printbind;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.config.EnableMongoAuditing;

@EnableMongoAuditing
@SpringBootApplication
public class PrintBindApplication {

    public static void main(String[] args) {
        SpringApplication.run(PrintBindApplication.class, args);
    }

}
