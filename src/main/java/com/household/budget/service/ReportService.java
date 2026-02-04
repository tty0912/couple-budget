package com.household.budget.service;

import com.household.budget.entity.TransactionType;
import com.household.budget.repository.TransactionRepository;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ReportService {

    private final TransactionRepository transactionRepository;

    public MonthlyReport getMonthlyReport(int year, int month) {
        YearMonth yearMonth = YearMonth.of(year, month);
        LocalDate startDate = yearMonth.atDay(1);
        LocalDate endDate = yearMonth.atEndOfMonth();

        BigDecimal totalIncome = transactionRepository.sumAmountByTypeAndDateBetween(
                TransactionType.INCOME, startDate, endDate);
        BigDecimal totalExpense = transactionRepository.sumAmountByTypeAndDateBetween(
                TransactionType.EXPENSE, startDate, endDate);

        if (totalIncome == null) totalIncome = BigDecimal.ZERO;
        if (totalExpense == null) totalExpense = BigDecimal.ZERO;

        Map<String, BigDecimal> incomeByCategory = toMap(
                transactionRepository.sumAmountByCategory(TransactionType.INCOME, startDate, endDate));
        Map<String, BigDecimal> expenseByCategory = toMap(
                transactionRepository.sumAmountByCategory(TransactionType.EXPENSE, startDate, endDate));

        Map<String, BigDecimal> incomeByMember = toMap(
                transactionRepository.sumAmountByMember(TransactionType.INCOME, startDate, endDate));
        Map<String, BigDecimal> expenseByMember = toMap(
                transactionRepository.sumAmountByMember(TransactionType.EXPENSE, startDate, endDate));

        return new MonthlyReport(
                year, month,
                totalIncome, totalExpense,
                totalIncome.subtract(totalExpense),
                incomeByCategory, expenseByCategory,
                incomeByMember, expenseByMember
        );
    }

    private Map<String, BigDecimal> toMap(List<Object[]> results) {
        Map<String, BigDecimal> map = new LinkedHashMap<>();
        for (Object[] row : results) {
            map.put((String) row[0], (BigDecimal) row[1]);
        }
        return map;
    }

    public DashboardData getDashboardData() {
        // 전체 자산 (모든 수입 - 모든 지출)
        BigDecimal totalIncome = transactionRepository.sumAllByType(TransactionType.INCOME);
        BigDecimal totalExpense = transactionRepository.sumAllByType(TransactionType.EXPENSE);
        if (totalIncome == null) totalIncome = BigDecimal.ZERO;
        if (totalExpense == null) totalExpense = BigDecimal.ZERO;
        BigDecimal totalAsset = totalIncome.subtract(totalExpense);

        // 이번 달 데이터
        LocalDate now = LocalDate.now();
        MonthlyReport currentMonth = getMonthlyReport(now.getYear(), now.getMonthValue());

        // 지난 달 데이터 (비교용)
        YearMonth lastMonth = YearMonth.from(now).minusMonths(1);
        MonthlyReport previousMonth = getMonthlyReport(lastMonth.getYear(), lastMonth.getMonthValue());

        return new DashboardData(totalAsset, totalIncome, totalExpense, currentMonth, previousMonth);
    }

    @Getter
    @RequiredArgsConstructor
    public static class DashboardData {
        private final BigDecimal totalAsset;
        private final BigDecimal totalIncome;
        private final BigDecimal totalExpense;
        private final MonthlyReport currentMonth;
        private final MonthlyReport previousMonth;
    }

    @Getter
    @RequiredArgsConstructor
    public static class MonthlyReport {
        private final int year;
        private final int month;
        private final BigDecimal totalIncome;
        private final BigDecimal totalExpense;
        private final BigDecimal balance;
        private final Map<String, BigDecimal> incomeByCategory;
        private final Map<String, BigDecimal> expenseByCategory;
        private final Map<String, BigDecimal> incomeByMember;
        private final Map<String, BigDecimal> expenseByMember;
    }
}
