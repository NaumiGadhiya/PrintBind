package com.printbind.projection;

import java.time.LocalDateTime;

public interface RecentViewProjection {

    Long getId();

    Long getUserId();

    Long getCategoryId();

    Long getProductId();

    LocalDateTime getCreatedDate();

    LocalDateTime getUpdatedDate();

}
