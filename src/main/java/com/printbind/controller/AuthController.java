package com.printbind.controller;

import com.printbind.model.AuthToken;
import com.printbind.model.response.GlobalResponse;
import com.printbind.payload.LoginPayload;
import com.printbind.repository.UserDeviceTokenRepository;
import com.printbind.service.AuthService;
import com.printbind.util.GlobalConstant;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController extends BaseController {

    private final AuthService authService;
    private final UserDeviceTokenRepository repo;

    public AuthController(AuthService authService, UserDeviceTokenRepository repo) {
        this.authService = authService;
        this.repo = repo;
    }

    @PostMapping("/register-device")
    public ResponseEntity<GlobalResponse> registerDeviceToken(
            @RequestParam Long userId,
            @RequestParam String deviceToken) {
        authService.registerDeviceToken(userId, deviceToken);
        return ok(null, "Device token saved");
    }

    @PostMapping("/generate-token")
    public ResponseEntity<GlobalResponse> authenticate(@RequestBody LoginPayload loginPayload) {
        AuthToken authToken = authService.authenticate(loginPayload);
        return ok(authToken, GlobalConstant.TOKEN_GENERATED);
    }
}
