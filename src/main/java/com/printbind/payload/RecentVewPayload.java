package com.printbind.payload;

import lombok.*;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RecentVewPayload {

    private Long userId;
    private Long categoryId;
    private Long productId;
}
