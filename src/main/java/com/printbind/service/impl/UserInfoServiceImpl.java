package com.printbind.service.impl;

import com.printbind.exception.InvalidRequestException;
import com.printbind.model.AuthToken;
import com.printbind.model.UserInfo;
import com.printbind.payload.LoginPayload;
import com.printbind.payload.UserPayload;
import com.printbind.repository.UserInfoRepository;
import com.printbind.service.JwtService;
import com.printbind.service.UserInfoService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@Slf4j
public class UserInfoServiceImpl implements UserInfoService {

    private final UserInfoRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public UserInfoServiceImpl(
            UserInfoRepository userRepository,
            AuthenticationManager authenticationManager,
            PasswordEncoder passwordEncoder,
            JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @Override
    public UserInfo signup(UserPayload userPayload) {
        if (userPayload == null) {
            return null;
        }
        UserInfo user = new UserInfo();
        BeanUtils.copyProperties(userPayload, user, "id", "alternativeAddress", "createdDate", "lastModifiedDate");
        user.setPassword(passwordEncoder.encode(userPayload.getPassword()));
        return userRepository.save(user);
    }

    @Override
    public AuthToken authenticate(LoginPayload loginPayload) {
        try {
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginPayload.getEmail(), loginPayload.getPassword()));
        } catch (Exception ex) {
            throw new InvalidRequestException("Invalid Username and password");
        }

        UserInfo authenticatedUser = userRepository.findByEmail(loginPayload.getEmail()).orElseThrow();
        String jwtToken = jwtService.generateToken(authenticatedUser);
        return AuthToken.builder()
                .token(jwtToken)
                .build();
    }

    @Override
    public List<UserInfo> getAll() {
        return userRepository.findAllByActiveIsTrue();
    }

    @Override
    public UserInfo getOne(String id) {
        return userRepository.findByIdAndActiveIsTrue(id).orElseThrow(() -> new NoSuchElementException("User not found: " + id));
    }

    @Override
    public UserInfo change(String id, UserPayload userPayload) {
        UserInfo existingUser = this.getOne(id);
        BeanUtils.copyProperties(userPayload, existingUser, "id", "alternativeAddress", "createdDate", "lastModifiedDate");
        existingUser.setPassword(passwordEncoder.encode(userPayload.getPassword()));
        return userRepository.save(existingUser);
    }

    @Override
    public void delete(String id) {
        UserInfo user = this.getOne(id);
        if (user != null) {
            userRepository.deleteById(id);
        }
    }
}
