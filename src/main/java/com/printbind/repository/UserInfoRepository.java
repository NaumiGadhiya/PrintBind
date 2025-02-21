package com.printbind.repository;

import com.printbind.model.UserInfo;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface UserInfoRepository extends CrudRepository<UserInfo, Long> {

    Optional<UserInfo> findByEmail(String email);

    Optional<UserInfo> findByIdAndActiveIsTrue(Long id);

    List<UserInfo> findAllByActiveIsTrue();
}
