package com.printbind.payload;

import com.printbind.model.Address;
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
    @NotBlank
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private Integer phone;
    private Boolean active;
    private List<Address> alternativeAddress;
}
