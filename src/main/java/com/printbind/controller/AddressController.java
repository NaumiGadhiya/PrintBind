package com.printbind.controller;


import com.printbind.model.Address;
import com.printbind.projection.AddressProjection;
import com.printbind.service.AddressService;
import org.springframework.data.projection.ProjectionFactory;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/address")
public class AddressController {

    private final AddressService addressService;
    private final ProjectionFactory projectionFactory;

    public AddressController(AddressService addressService,
                             ProjectionFactory projectionFactory) {
        this.addressService = addressService;
        this.projectionFactory = projectionFactory;
    }

    @GetMapping
    List<AddressProjection> getAll() {
        return addressService.getAll().stream()
                .map(x -> projectionFactory.createProjection(AddressProjection.class, x))
                .toList();
    }

    @GetMapping("{id}")
    AddressProjection getOne(@PathVariable String id) {
        return projectionFactory.createProjection(AddressProjection.class,
                addressService.getOne(id));
    }

    @PostMapping
    AddressProjection create(@RequestBody Address address) {
        return projectionFactory.createProjection(AddressProjection.class,
                addressService.create(address));
    }

    @PutMapping("{id}")
    AddressProjection change(@PathVariable String id, @RequestBody Address address) {
        return projectionFactory.createProjection(AddressProjection.class,
                addressService.change(id, address));
    }

    @DeleteMapping
    void delete(@PathVariable String id){
        addressService.delete(id);
    }
}
