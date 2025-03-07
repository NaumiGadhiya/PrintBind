package com.printbind.service.impl;

import com.printbind.model.Address;
import com.printbind.model.UserInfo;
import com.printbind.payload.AddressPayload;
import com.printbind.repository.AddressRepository;
import com.printbind.service.AddressService;
import com.printbind.service.UserInfoService;
import jakarta.persistence.EntityNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@Slf4j
public class AddressServiceImpl implements AddressService {

    private final AddressRepository addressRepository;
    private final UserInfoService userInfoService;

    public AddressServiceImpl(AddressRepository addressRepository,
                              UserInfoService userInfoService) {
        this.addressRepository = addressRepository;
        this.userInfoService = userInfoService;
    }

    @Override
    public Address create(AddressPayload addressPayload) {
        UserInfo user = userInfoService.getOne(Long.parseLong(addressPayload.getUserId()));

        if (user == null) {
            throw new EntityNotFoundException("User with ID " + addressPayload.getUserId() + " not found");
        }

        Address address = new Address();
        BeanUtils.copyProperties(addressPayload, address, "userId");
        address.setUser(user);

        return addressRepository.save(address);
    }

    @Override
    public List<Address> getAll() {
        return addressRepository.findAll();
    }

    @Override
    public Address getOne(String id) {
        return addressRepository.findById(Long.parseLong(id))
                .orElseThrow(() -> new NoSuchElementException("Address not found with ID: " + id));
    }

    @Override
    public Address change(String addressId, AddressPayload addressPayload) {
        Address existingAddress = this.getOne(addressId);
        BeanUtils.copyProperties(addressPayload, existingAddress, "id", "userId");
        return addressRepository.save(existingAddress);
    }

    @Override
    public void delete(String id) {
        Address address = this.getOne(id);
        addressRepository.delete(address);
    }

    @Override
    public List<Address> getUsersAddress(String userId) {
        UserInfo user = userInfoService.getOne(Long.parseLong(userId));
        return addressRepository.findAllByUser(user);
    }
}
