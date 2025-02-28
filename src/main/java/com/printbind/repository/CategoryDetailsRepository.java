package com.printbind.repository;

import com.printbind.model.CategoryDetails;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoryDetailsRepository extends JpaRepository<CategoryDetails, Long> {

    List<CategoryDetails> findByCategoryNameIgnoreCase(String categoryName);
}
