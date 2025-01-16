package com.printbind.controller;


import com.printbind.model.Address;
import com.printbind.service.AddressService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/address")
public class AddressController {

    private final AddressService addressService;

    public AddressController(AddressService addressService) {
        this.addressService = addressService;
    }

    @GetMapping
    List<Address> getAll(){
        return addressService.getAll();
    }

    @GetMapping("{id}")
    Address getOne(@PathVariable String id){
        return addressService.getOne(id);
    }

    @PostMapping
    Address create(@RequestBody Address address){
        return addressService.create(address);
    }

    @PutMapping("{id}")
    Address change(@PathVariable String id, @RequestBody Address address){
        return addressService.change(id, address);
    }

    @DeleteMapping
    void delete(@PathVariable String id){
        addressService.delete(id);
    }
}
