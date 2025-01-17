package com.printbind.service;

import com.printbind.model.AuthToken;
import com.printbind.model.UserInfo;
import com.printbind.payload.LoginPayload;
import com.printbind.payload.UserPayload;

import java.util.List;

public interface UserInfoService {

    UserInfo signup(UserPayload user);

    AuthToken authenticate(LoginPayload loginPayload);

//    UserInfo create(UserPayload userPayload);

    List<UserInfo> getAll();

    UserInfo getOne(String id);

    UserInfo change(String id, UserPayload userPayload);

    void delete(String id);
}
