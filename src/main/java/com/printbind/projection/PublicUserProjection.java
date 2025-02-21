package com.printbind.projection;

import java.util.Date;
import java.util.List;

public interface PublicUserProjection extends UserProjection {

    List<AddressProjection> getAddresses();

    Date getCreatedDate();

    Date getLastModifiedDate();
}
