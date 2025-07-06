package com.printbind.projection;

import java.time.LocalDateTime;

public interface CategoryProjection {

    Long getId();

    String getCategoryName();

    byte[] getImage();

    Integer getItemCount();

    LocalDateTime getCreatedDate();

    LocalDateTime getUpdatedDate();

}
