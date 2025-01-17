package com.printbind.repository;

import com.printbind.model.UserInfo;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface UserInfoRepository extends MongoRepository<UserInfo, String> {

    Optional<UserInfo> findByEmail(String email);

    Optional<UserInfo> findByIdAndActiveIsTrue(String id);

    List<UserInfo> findAllByActiveIsTrue();
}
