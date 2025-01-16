package com.printbind.controller;

import com.printbind.exception.InvalidRequestException;
import com.printbind.payload.AuthToken;
import com.printbind.payload.UserPayload;
import com.printbind.projection.UserProjection;
import com.printbind.payload.LoginPayload;
import com.printbind.model.UserInfo;
import com.printbind.service.JwtService;
import com.printbind.service.UserInfoService;
import org.springframework.data.projection.ProjectionFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/user")
public class UserInfoController {

    private final UserInfoService userService;
    private final JwtService jwtService;
    private final ProjectionFactory projectionFactory;

    public UserInfoController(UserInfoService userService,
                              JwtService jwtService,
                              ProjectionFactory projectionFactory) {
        this.userService = userService;
        this.jwtService = jwtService;
        this.projectionFactory = projectionFactory;
    }

    @PostMapping("/signup")
    public UserProjection register(@Valid @RequestBody UserPayload userPayload,
                                   BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            throw new InvalidRequestException("Validation issues", bindingResult);
        }
        return projectionFactory.createProjection(UserProjection.class,
                userService.signup(userPayload));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthToken> authenticate(@RequestBody LoginPayload loginPayload) throws Exception {
//        UserInfo authenticatedUser = userService.authenticate(loginPayload);
//
//        String jwtToken = jwtService.generateToken(authenticatedUser);
//
//        AuthToken loginResponse = AuthToken.builder()
//                .token(jwtToken)
//                .build();
        return ResponseEntity.ok(userService.authenticate(loginPayload));
    }

    @GetMapping
    List<UserProjection> getAll(){
        return userService.getAll().stream()
                .map(x -> projectionFactory.createProjection(UserProjection.class, x))
                .collect(Collectors.toList());
    }

    @GetMapping("{id}")
    UserProjection getOne(@PathVariable String id){
        return projectionFactory.createProjection(UserProjection.class,
                userService.getOne(id));
    }

    @PutMapping("{id}")
    UserProjection change(@PathVariable String id, @RequestBody UserPayload user){
        return projectionFactory.createProjection(UserProjection.class,
                userService.change(id, user));
    }

    @DeleteMapping
    void delete(@PathVariable String id){
        userService.delete(id);
    }
}
