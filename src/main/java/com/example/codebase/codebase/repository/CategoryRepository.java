package com.example.codebase.codebase.repository;

import com.example.codebase.codebase.entity.Category;
import com.example.codebase.codebase.entity.Group;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Integer> {
    Optional<Category> findByIdFE(String idFE);

    boolean existsByCategoryname(String category);

    List<Category> findByGroup(Group group);

    boolean existsByIdFE(String categoryIdFE);
}
