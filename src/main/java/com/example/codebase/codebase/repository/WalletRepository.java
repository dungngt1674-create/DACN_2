package com.example.codebase.codebase.repository;

import com.example.codebase.codebase.entity.User;
import com.example.codebase.codebase.entity.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface WalletRepository extends JpaRepository<Wallet, Long> {

    Optional<Wallet> findByIdFE(String idFe);

    boolean existsByWalletName(String walletName);


    List<Wallet> findByUserIdFE(String userIdFE);

    List<Wallet> findByUser(User user);

    boolean existsByIdFE(String walletIdFE);
}
