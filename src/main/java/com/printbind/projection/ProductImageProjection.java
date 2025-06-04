package com.printbind.projection;

public interface ProductImageProjection {
    Long getId();

    byte[] getImageData();

    String getImageName();

    String getImageType();

    boolean getIsPrimary();
}
