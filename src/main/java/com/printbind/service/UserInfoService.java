package com.printbind.service;

import com.printbind.model.AuthToken;
import com.printbind.model.ErrorResponse;
import com.printbind.model.UserInfo;
import com.printbind.payload.LoginPayload;
import com.printbind.payload.UserPayload;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface UserInfoService {

    UserInfo signup(UserPayload user);

    List<UserInfo> getAll();

    UserInfo getOne(Long id);

    UserInfo change(Long id, UserPayload userPayload);

    void delete(Long id);

    ErrorResponse uploadImage(MultipartFile file) throws IOException;

    byte[] downloadImageById(Long id);
}
