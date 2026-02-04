package com.household.budget.repository;

import com.household.budget.entity.Transaction;
import com.household.budget.entity.TransactionType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByDateBetweenOrderByDateDescCreatedAtDesc(LocalDate startDate, LocalDate endDate);

    List<Transaction> findByTypeAndDateBetween(TransactionType type, LocalDate startDate, LocalDate endDate);

    @Query("SELECT t FROM Transaction t WHERE YEAR(t.date) = :year AND MONTH(t.date) = :month ORDER BY t.date DESC, t.createdAt DESC")
    List<Transaction> findByYearAndMonth(@Param("year") int year, @Param("month") int month);

    @Query("SELECT SUM(t.amount) FROM Transaction t WHERE t.type = :type AND t.date BETWEEN :startDate AND :endDate")
    java.math.BigDecimal sumAmountByTypeAndDateBetween(
            @Param("type") TransactionType type,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate
    );

    @Query("SELECT t.category.name, SUM(t.amount) FROM Transaction t " +
            "WHERE t.type = :type AND t.date BETWEEN :startDate AND :endDate " +
            "GROUP BY t.category.id, t.category.name ORDER BY SUM(t.amount) DESC")
    List<Object[]> sumAmountByCategory(
            @Param("type") TransactionType type,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate
    );

    @Query("SELECT t.member.name, SUM(t.amount) FROM Transaction t " +
            "WHERE t.type = :type AND t.date BETWEEN :startDate AND :endDate " +
            "GROUP BY t.member.id, t.member.name")
    List<Object[]> sumAmountByMember(
            @Param("type") TransactionType type,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate
    );

    @Query("SELECT SUM(t.amount) FROM Transaction t WHERE t.type = :type")
    java.math.BigDecimal sumAllByType(@Param("type") TransactionType type);

    List<Transaction> findTop5ByOrderByCreatedAtDesc();
}
