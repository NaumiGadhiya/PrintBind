package com.printbind.service.impl;

import com.printbind.exception.InvalidRequestException;
import com.printbind.model.AuthToken;
import com.printbind.model.UserInfo;
import com.printbind.payload.LoginPayload;
import com.printbind.repository.UserInfoRepository;
import com.printbind.service.AuthService;
import com.printbind.service.JwtService;
import com.printbind.util.GlobalConstant;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;

@Service
@Slf4j
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserInfoRepository userRepository;

    public AuthServiceImpl(AuthenticationManager authenticationManager,
                           JwtService jwtService,
                           UserInfoRepository userRepository) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.userRepository = userRepository;
    }

    @Override
    public AuthToken authenticate(LoginPayload loginPayload) {
        try {
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginPayload.getEmail(), loginPayload.getPassword()));
        } catch (Exception ex) {
            throw new InvalidRequestException("Invalid Username and password");
        }

        UserInfo authenticatedUser = userRepository.findByEmail(loginPayload.getEmail())
                .orElseThrow(() -> new NoSuchElementException(GlobalConstant.USER_NOT_FOUND_MSG));

        Map<String, Object> extraClaims = new HashMap<>();
        extraClaims.put("isAdmin", authenticatedUser.getIsAdmin());
        extraClaims.put("userId", authenticatedUser.getId());
        extraClaims.put("role", authenticatedUser.getIsAdmin() ? "ROLE_ADMIN" : "ROLE_USER");

        String jwtToken = jwtService.generateToken(extraClaims, authenticatedUser);
        return AuthToken.builder()
                .token(jwtToken)
                .userId(authenticatedUser.getId())
                .build();
    }
}
