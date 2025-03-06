package com.printbind.repository;

import com.printbind.model.Address;
import com.printbind.model.UserInfo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AddressRepository extends JpaRepository<Address, Long> {

    Optional<Address> findByPostcodeAndCityAndCountry(String postcode, String city, String country);

    List<Address> findAllByUser(UserInfo user);
}
