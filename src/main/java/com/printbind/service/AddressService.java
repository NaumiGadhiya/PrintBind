package com.printbind.service;

import com.printbind.model.Address;

import java.util.List;

public interface AddressService {

    Address create(Address address);

    List<Address> getAll();

    Address getOne(String id);

    Address change(String id, Address address);

    void delete(String id);
}
