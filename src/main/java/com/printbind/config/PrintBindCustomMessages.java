package com.printbind.config;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

@Component
@PropertySource("classpath:printbind/custom-message.properties")
@Getter
public class PrintBindCustomMessages {

    @Value("${create-new-product-msg}")
    private String createNewProductMessage;
}
