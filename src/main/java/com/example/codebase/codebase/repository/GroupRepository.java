package com.example.codebase.codebase.repository;

import com.example.codebase.codebase.entity.Group;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

@Repository
public interface GroupRepository extends JpaRepository<Group, Integer> {

    Optional<Group> findByIdFE(String idFE);

    boolean existsByGroupName(String walletName);

    Optional<Group> findByGroupName(String expense);
}
