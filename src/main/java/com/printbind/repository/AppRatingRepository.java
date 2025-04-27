package com.printbind.repository;

import com.printbind.model.AppRating;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AppRatingRepository extends JpaRepository<AppRating, Long> {

    List<AppRating> findByStar(Double star);

    Optional<AppRating> findByUserId(Long userId);
}
