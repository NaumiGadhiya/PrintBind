package com.printbind.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/orders")
public class OrderController extends BaseController {

    @PostMapping("/place")
    public ResponseEntity<?> placeOrder(@RequestBody Map<String, Long> requestData) {

        return null;
    }
}
