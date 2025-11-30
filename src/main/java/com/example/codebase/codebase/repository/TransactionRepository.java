package com.example.codebase.codebase.repository;

import com.example.codebase.codebase.dto.response.MonthCategoryResponse;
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

    @Query("""
    SELECT SUM(t.amount) 
    FROM Transaction t
    JOIN t.category c
    JOIN c.group g
    JOIN t.wallet w
    JOIN w.user u
    WHERE g.groupName = :groupName
      AND FUNCTION('MONTH', t.date) = :month
      AND FUNCTION('YEAR', t.date) = :year
      AND u.idFE = :uIdFE
""")
    Double sumAmountByGroupAndMonth(
            @Param("uIdFE") String uIdFE,
            @Param("groupName") String groupName,
            @Param("month") int month,
            @Param("year") int year
    );


    @Query(value = """
            SELECT 
                c.categoryname AS categoryName, 
                SUM(t.amount) AS totalAmount
            FROM transactions t
            JOIN categories c ON t.category_id = c.id
            JOIN groups g ON c.group_id = g.id
            JOIN wallets w ON t.wallet_id = w.id
            JOIN users u ON w.user_id = u.id
            WHERE 
                MONTH(t.date) = :month
                AND YEAR(t.date) = :year
                AND u.idfe = :uIdFE
                AND g.group_name = :groupName
            GROUP BY c.categoryname
        
    """, nativeQuery = true)
    List<Object[]> getTotalAmountByCategoryNative(
            @Param("uIdFE") String uIdFE,
            @Param("groupName") String groupName,
            @Param("month") int month,
            @Param("year") int year
    );

    @Query(
            value = """
            SELECT SUM(wallet_net) AS total_net
            FROM (
                SELECT 
                    w.id AS wallet_id,
                    SUM(CASE WHEN g.group_name = 'Income' THEN t.amount ELSE 0 END) -
                    SUM(CASE WHEN g.group_name = 'Expense' THEN t.amount ELSE 0 END) AS wallet_net
                FROM transactions t
                JOIN wallets w ON t.wallet_id = w.id
                JOIN categories c ON t.category_id = c.id
                JOIN groups g ON g.id = c.group_id
                JOIN users u ON w.user_id = u.id
                WHERE u.id_fe = :uIdFE
                GROUP BY w.id
            ) AS per_wallet
        """,
            nativeQuery = true
    )
    Double getTotalNetByUser(@Param("uIdFE") String uIdFE);


}
