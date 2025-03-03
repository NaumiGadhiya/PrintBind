package com.printbind.controller.wpintegration;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.List;

@Repository
public interface MessageRepository extends JpaRepository<Message, Long> {

    List<Message> findByUserIdOrderByTimestampAsc(Long userId);

    Optional<Message> findTopByUserOrderByTimestampDesc(User user);
}
