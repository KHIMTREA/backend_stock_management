package com.testing.demo.feature.category;


import com.testing.demo.domain.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category,Long> {

    Optional<Category> findByUuid(String uuid);
    Optional<Category> findById(Long id);
}
