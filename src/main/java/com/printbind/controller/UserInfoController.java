package com.printbind.controller;

import com.printbind.exception.InvalidRequestException;
import com.printbind.model.response.GlobalResponse;
import com.printbind.payload.UserPayload;
import com.printbind.projection.PublicUserProjection;
import com.printbind.service.UserInfoService;
import com.printbind.util.GlobalConstant;
import org.springframework.data.projection.ProjectionFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.Valid;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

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

    @PostMapping(value = "/signup", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<GlobalResponse> signup(
            @RequestPart("userPayload") @Valid UserPayload userPayload,
            @RequestPart(value = "profileImage", required = false) MultipartFile profileImage,
            BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            throw new InvalidRequestException("Validation issues", bindingResult);
        }

        if (profileImage != null && !profileImage.isEmpty()) {
            try {
                userPayload.setProfileImage(profileImage.getBytes());
            } catch (IOException e) {
                throw new InvalidRequestException("Error processing profile image");
            }
        }

        PublicUserProjection userProjection = projectionFactory.createProjection(
                PublicUserProjection.class, userService.signup(userPayload));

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

    @PutMapping(value = "{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<GlobalResponse> change(
            @PathVariable Long id,
            @RequestPart("userPayload") @Valid UserPayload userPayload,
            @RequestPart(value = "profileImage", required = false) MultipartFile profileImage) {

        if (profileImage != null && !profileImage.isEmpty()) {
            try {
                userPayload.setProfileImage(profileImage.getBytes());
            } catch (IOException e) {
                throw new InvalidRequestException("Error processing profile image");
            }
        }

        PublicUserProjection updatedUser = projectionFactory.createProjection(
                PublicUserProjection.class, userService.change(id, userPayload));

        return ok(updatedUser, GlobalConstant.UPDATE_SUCCESS_MSG);
    }

    @DeleteMapping("{id}")
    ResponseEntity<GlobalResponse> delete(@PathVariable Long id) {
        userService.delete(id);
        return ok(null, GlobalConstant.DELETE_SUCCESS_MSG);
    }
}
