package com.example.codebase.codebase.repository;

import com.example.codebase.codebase.entity.Transaction;
import com.example.codebase.codebase.entity.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Integer> {
    Optional<Transaction> findByIdFE(String idFE);

    boolean existsByIdFE(String Transaciton );

    List<Transaction> findByWallet(Wallet wallet);


    List<Transaction> findByCategory_Group_GroupNameIgnoreCase(String groupName);

    @Query("""
    SELECT t FROM Transaction t
    JOIN t.category c
    JOIN c.group g
    WHERE t.wallet.id = :walletId
      AND LOWER(TRIM(g.groupName)) = LOWER(TRIM(:groupName))
""")
    List<Transaction> findByWalletAndCategoryGroup(
            @Param("walletId") Integer walletId,
            @Param("groupName") String groupName
    );


    @Query("""
         SELECT t FROM Transaction t
            JOIN t.wallet w
            JOIN t.category c
            JOIN w.user u
            WHERE u.idFE = :uIdFE
         """)
    List<Transaction> findByUserId(@Param("uIdFE") String uIdFe );

    @Query("""
    SELECT t FROM Transaction t
    JOIN t.wallet w
    JOIN w.user u
    LEFT JOIN t.category c
    LEFT JOIN c.group g
     WHERE u.idFE = :uIdFE
""")
    List<Transaction> findTransactionsByUserId(@Param("uIdFE") String uIdFe);


}
