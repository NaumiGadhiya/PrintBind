package com.printbind.projection;

import org.springframework.beans.factory.annotation.Value;

import java.util.Date;
import java.util.List;

public interface PublicUserProjection extends UserProjection {

    List<AddressProjection> getAddresses();

    Date getCreatedDate();

    Date getLastModifiedDate();

    @Value("#{target.profileImage != null ? T(java.util.Base64).getEncoder().encodeToString(target.profileImage) : null}")
    String getProfileImage();
}
