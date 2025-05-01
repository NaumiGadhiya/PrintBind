package com.printbind.repository;

import com.printbind.model.RecentView;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RecentViewRepository extends JpaRepository<RecentView, Long> {
    List<RecentView> findTop5ByUserIdOrderByUpdatedDateDesc(Long userId);
}
