package com.printbind.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Document
public class Address {

    @Id
    private String id;
    private String addressLine1;
    private String addressLine2;
    private String area;
    private String postcode;
    private String city;
    private String state;
    private String country;
}
