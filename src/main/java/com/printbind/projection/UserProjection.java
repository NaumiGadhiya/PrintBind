package com.printbind.projection;

import com.printbind.model.Address;

import java.util.Date;
import java.util.List;

public interface UserProjection {
     String getId();

     String getFirstName();

     String getLastName();

     String getEmail();

     Integer getPhone();

     Boolean getActive();

     List<Address> getAlternativeAddress();

     Date getCreatedDate();

     Date getLastModifiedDate();
}
