package com.printbind.controller;

import com.printbind.exception.InvalidRequestException;
import com.printbind.model.error.CustomError;
import com.printbind.model.response.GlobalResponse;
import com.printbind.payload.UserPayload;
import com.printbind.projection.PublicUserProjection;
import com.printbind.service.UserInfoService;
import com.printbind.util.GlobalConstant;
import org.apache.catalina.User;
import org.springframework.data.projection.ProjectionFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/user")
public class UserInfoController extends BaseController {

    private final UserInfoService userService;
    private final ProjectionFactory projectionFactory;

    public UserInfoController(UserInfoService userService,
                              ProjectionFactory projectionFactory) {
        this.userService = userService;
        this.projectionFactory = projectionFactory;
    }

    @PostMapping("/signup")
    public ResponseEntity<GlobalResponse> signup(@Valid @RequestBody UserPayload userPayload,
                                                 BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            throw new InvalidRequestException("Validation issues", bindingResult);
        }
        PublicUserProjection userProjection = projectionFactory.createProjection(PublicUserProjection.class,
                userService.signup(userPayload));

        return ok(userProjection, GlobalConstant.CREATE_SUCCESS_MSG);
    }

    @GetMapping
    ResponseEntity<GlobalResponse> getAll() {
        List<PublicUserProjection> users = userService.getAll().stream()
                .map(x -> projectionFactory.createProjection(PublicUserProjection.class, x))
                .toList();
        if (users.isEmpty()) {
            return ok(Collections.emptyList(), GlobalConstant.NO_RECORD_FOUND_MSG);
        }
        return ok(users, GlobalConstant.RETRIEVE_SUCCESS_MSG);
    }

    @GetMapping("{id}")
    ResponseEntity<GlobalResponse> getOne(@PathVariable Long id) {
        PublicUserProjection userProjection = projectionFactory.createProjection(PublicUserProjection.class,
                userService.getOne(id));
        return ok(userProjection, GlobalConstant.RETRIEVE_SUCCESS_MSG);
    }

    @PutMapping("{id}")
    ResponseEntity<GlobalResponse> change(@PathVariable Long id, @RequestBody UserPayload user) {
        PublicUserProjection updatedUser = projectionFactory.createProjection(PublicUserProjection.class,
                userService.change(id, user));
        return ok(updatedUser, GlobalConstant.UPDATE_SUCCESS_MSG);
    }

    @DeleteMapping("{id}")
    ResponseEntity<GlobalResponse> delete(@PathVariable Long id) {
        userService.delete(id);
        return ok(null, GlobalConstant.DELETE_SUCCESS_MSG);
    }
}
