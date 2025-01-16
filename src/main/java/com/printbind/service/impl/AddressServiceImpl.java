package com.printbind.service.impl;

import com.printbind.model.Address;
import com.printbind.repository.AddressRepository;
import com.printbind.service.AddressService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class AddressServiceImpl implements AddressService {

    private final AddressRepository addressRepository;

    public AddressServiceImpl(AddressRepository addressRepository) {
        this.addressRepository = addressRepository;
    }

    @Override
    public Address create(Address address) {
        return addressRepository.save(address);
    }

    @Override
    public List<Address> getAll() {
        return null;
    }

    @Override
    public Address getOne(String id) {
        return null;
    }

    @Override
    public Address change(String id, Address address) {
        return null;
    }

    @Override
    public void delete(String id) {
    }
}
