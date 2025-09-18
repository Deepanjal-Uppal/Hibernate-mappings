package com.Mappings.Repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

import com.Mappings.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long>{
	Optional<Category> findByNameIgnoreCase(String name);
}
