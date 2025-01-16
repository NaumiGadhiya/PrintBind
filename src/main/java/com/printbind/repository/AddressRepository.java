package com.printbind.repository;

import com.printbind.model.Address;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface AddressRepository extends MongoRepository<Address, String> {

    Optional<Address> findByPostcodeAndCityAndCountry(String postcode, String city, String country);
}
