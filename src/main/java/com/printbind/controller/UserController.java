package com.printbind.controller;

import com.printbind.model.User;
import com.printbind.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping
    User save(@RequestBody User user){
        return userService.save(user);
    }
}
