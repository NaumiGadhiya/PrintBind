package com.printbind.payload;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AppRatingPayload {

    @NotEmpty(message = "Rating Id can not be empty.")
    @NotNull(message = "Rating Id can not be null.")
    private Long id;

    @NotEmpty(message = "Rating Message can not be empty.")
    @NotNull(message = "Rating Message can not be null.")
    private Long userId;

    @NotEmpty(message = "Username can not be empty.")
    @NotNull(message = "Username can not be null.")
    private String userName;

    private String message;

    @NotEmpty(message = "Rating Star can not be empty.")
    @NotNull(message = "Rating Star can not be null.")
    private Integer star;

    private LocalDateTime createdDate;
}
