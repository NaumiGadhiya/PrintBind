package com.printbind.service;

import com.printbind.model.UserInfo;
import com.printbind.payload.AuthToken;
import com.printbind.payload.LoginPayload;
import com.printbind.payload.UserPayload;

import java.util.List;

public interface UserInfoService {

    UserInfo signup(UserPayload user);

    AuthToken authenticate(LoginPayload loginPayload) throws Exception;

//    UserInfo create(UserPayload userPayload);

    List<UserInfo> getAll();

    UserInfo getOne(String id);

    UserInfo change(String id, UserPayload userPayload);

    void delete(String id);
}
