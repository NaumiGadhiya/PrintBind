package com.printbind.repository;

import com.printbind.model.UserDeviceToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface UserDeviceTokenRepository extends JpaRepository<UserDeviceToken, Long> {
    boolean existsByDeviceToken(String token);

    void deleteByDeviceToken(String token);

    List<UserDeviceToken> findAll();

    @Query("""
            select t.deviceToken
              from UserDeviceToken t
             where t.user.isAdmin = false
            """)
    List<String> findTokensOfNonAdminUsers();

    @Query("select count(t) from UserDeviceToken t where t.user.isAdmin = false")
    long countTokensOfNonAdminUsers();
}
