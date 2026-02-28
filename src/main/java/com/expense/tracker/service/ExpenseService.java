package com.expense.tracker.service;

import com.expense.tracker.dto.ExpenseRequest;
import com.expense.tracker.dto.ExpenseResponse;
import com.expense.tracker.dto.ExpenseSummary;

import java.time.LocalDate;
import java.util.List;

public interface ExpenseService {

    ExpenseResponse createExpense(ExpenseRequest request);

    ExpenseResponse getExpenseById(Long id);

    List<ExpenseResponse> getAllExpenses();

    List<ExpenseResponse> getExpensesByDateRange(LocalDate startDate, LocalDate endDate);

    List<ExpenseResponse> getExpensesByCategory(Long categoryId);

    List<ExpenseResponse> getExpensesWithFilters(Long categoryId, LocalDate startDate, LocalDate endDate);

    ExpenseResponse updateExpense(Long id, ExpenseRequest request);

    void deleteExpense(Long id);

    ExpenseSummary getExpenseSummary(LocalDate startDate, LocalDate endDate);
}

