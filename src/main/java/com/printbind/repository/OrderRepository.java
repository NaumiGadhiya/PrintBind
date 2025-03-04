package com.printbind.repository;

import com.printbind.model.Order;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    @Query("SELECT COUNT(o) > 0 FROM Order o JOIN o.orderItems oi WHERE o.userId = :userId AND oi.product.id = :productId")
    boolean existsByUserIdAndProductId(Long userId, Long productId);

    @Query("SELECT o.id FROM Order o WHERE o.userId = :userId")
    List<Long> findOrderIdsByUserId(Long userId);
}

