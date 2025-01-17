package com.printbind.service.impl;

import com.printbind.model.Address;
import com.printbind.repository.AddressRepository;
import com.printbind.service.AddressService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@Slf4j
public class AddressServiceImpl implements AddressService {

    private final AddressRepository addressRepository;

    public AddressServiceImpl(AddressRepository addressRepository) {
        this.addressRepository = addressRepository;
    }

    @Override
    public Address create(Address address) {
        if (address == null) {
            return null;
        }
        return addressRepository.save(address);
    }

    @Override
    public List<Address> getAll() {
        return addressRepository.findAll();
    }

    @Override
    public Address getOne(String id) {
        return addressRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Address not found: " + id));
    }

    @Override
    public Address change(String id, Address address) {
        Address existingAddress = this.getOne(id);
        BeanUtils.copyProperties(address, existingAddress, "id");
        return addressRepository.save(existingAddress);
    }

    @Override
    public void delete(String id) {
        Address existingAddress = this.getOne(id);
        if (existingAddress != null) {
            addressRepository.deleteById(id);
        }
    }
}
