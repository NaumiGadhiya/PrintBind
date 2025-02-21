package com.printbind.service;

import com.printbind.model.AuthToken;
import com.printbind.payload.LoginPayload;

public interface AuthService {
    AuthToken authenticate(LoginPayload loginPayload);
}
