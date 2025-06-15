package com.printbind.payload;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserPayload {
    @NotBlank(message = "first name must be required")
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private String companyName;
    private String phone;
    private Boolean active;
    private List<AddressPayload> addresses;
    private byte[] profileImage;
}
