package com.printbind.service;

import com.printbind.model.Address;
import com.printbind.payload.AddressPayload;

import java.util.List;

public interface AddressService {

    Address create(AddressPayload addressPayload);

    List<Address> getAll();

    Address getOne(String id);

    Address change(String addressId, AddressPayload addressPayload);

    void delete(String id);

    List<Address> getUsersAddress(String userId);
}
