package com.printbind.controller;


import com.printbind.model.response.GlobalResponse;
import com.printbind.payload.AddressPayload;
import com.printbind.projection.AddressProjection;
import com.printbind.service.AddressService;
import com.printbind.util.GlobalConstant;
import org.springframework.data.projection.ProjectionFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/address")
public class AddressController extends BaseController {

    private final AddressService addressService;
    private final ProjectionFactory projectionFactory;

    public AddressController(AddressService addressService,
                             ProjectionFactory projectionFactory) {
        this.addressService = addressService;
        this.projectionFactory = projectionFactory;
    }

    @PostMapping
    public ResponseEntity<GlobalResponse> create(@RequestBody AddressPayload addressPayload) {
        AddressProjection addressProjection = projectionFactory.createProjection(
                AddressProjection.class, addressService.create(addressPayload));
        return ok(addressProjection, GlobalConstant.CREATE_SUCCESS_MSG);
    }

    @GetMapping
    public ResponseEntity<GlobalResponse> getAll() {
        List<AddressProjection> addresses = addressService.getAll().stream()
                .map(x -> projectionFactory.createProjection(AddressProjection.class, x))
                .toList();

        if (addresses.isEmpty()) {
            return ok(Collections.emptyList(), GlobalConstant.NO_RECORD_FOUND_MSG);
        }
        return ok(addresses, GlobalConstant.RETRIEVE_SUCCESS_MSG);
    }

    @GetMapping("{id}")
    public ResponseEntity<GlobalResponse> getOne(@PathVariable String id) {
        AddressProjection addressProjection = projectionFactory.createProjection(
                AddressProjection.class, addressService.getOne(id));
        return ok(addressProjection, GlobalConstant.RETRIEVE_SUCCESS_MSG);
    }

    @PutMapping("{addressId}")
    public ResponseEntity<GlobalResponse> change(@PathVariable String addressId,
                                                 @RequestBody AddressPayload addressPayload) {
        AddressProjection updatedAddress = projectionFactory.createProjection(
                AddressProjection.class, addressService.change(addressId, addressPayload));
        return ok(updatedAddress, GlobalConstant.UPDATE_SUCCESS_MSG);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<GlobalResponse> delete(@PathVariable String id) {
        addressService.delete(id);
        return ok(null, GlobalConstant.DELETE_SUCCESS_MSG);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<GlobalResponse> getUsersAddress(@PathVariable String userId) {
        List<AddressProjection> addressProjections = addressService.getUsersAddress(userId)
                .stream()
                .map(address -> projectionFactory.createProjection(AddressProjection.class, address))
                .toList();
        return ok(addressProjections, GlobalConstant.RETRIEVE_SUCCESS_MSG);
    }
}
