package com.printbind.repository;

import com.printbind.model.Address;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AddressRepository extends JpaRepository<Address, Long> {

    Optional<Address> findByPostcodeAndCityAndCountry(String postcode, String city, String country);
}
