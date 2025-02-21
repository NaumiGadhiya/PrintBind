package com.printbind.controller;

import com.printbind.model.AuthToken;
import com.printbind.model.response.GlobalResponse;
import com.printbind.payload.LoginPayload;
import com.printbind.service.AuthService;
import com.printbind.service.UserInfoService;
import com.printbind.util.GlobalConstant;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController extends BaseController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/generate-token")
    public ResponseEntity<GlobalResponse> authenticate(@RequestBody LoginPayload loginPayload) {
        AuthToken authToken = authService.authenticate(loginPayload);
        return ok(authToken, GlobalConstant.TOKEN_GENERATED);
    }
}
