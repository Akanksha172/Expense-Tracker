package com.expense.tracker.dao;

import com.expense.tracker.model.Expense;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Mapper
public interface ExpenseMapper {

    void insert(Expense expense);

    Optional<Expense> findById(@Param("id") Long id);

    List<Expense> findByUserId(@Param("userId") Long userId);

    List<Expense> findByUserIdAndDateRange(
            @Param("userId") Long userId,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate
    );

    List<Expense> findByUserIdAndCategoryId(
            @Param("userId") Long userId,
            @Param("categoryId") Long categoryId
    );

    void update(Expense expense);

    void deleteById(@Param("id") Long id);

    List<Expense> findByUserIdWithFilters(
            @Param("userId") Long userId,
            @Param("categoryId") Long categoryId,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate
    );
}

