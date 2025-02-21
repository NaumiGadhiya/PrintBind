package com.printbind.payload;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AddressPayload {
    private String addressLine1;
    private String addressLine2;
    private String postcode;
    private String city;
    private String state;
    private String country;
    private String userId;
}
