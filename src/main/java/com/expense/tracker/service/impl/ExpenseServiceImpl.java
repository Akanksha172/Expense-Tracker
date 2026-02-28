package com.expense.tracker.service.impl;

import com.expense.tracker.dao.CategoryMapper;
import com.expense.tracker.dao.ExpenseMapper;
import com.expense.tracker.dto.ExpenseRequest;
import com.expense.tracker.dto.ExpenseResponse;
import com.expense.tracker.dto.ExpenseSummary;
import com.expense.tracker.exception.ResourceNotFoundException;
import com.expense.tracker.exception.UnauthorizedException;
import com.expense.tracker.model.Expense;
import com.expense.tracker.service.ExpenseService;
import com.expense.tracker.util.SecurityUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExpenseServiceImpl implements ExpenseService {

    private final ExpenseMapper expenseMapper;
    private final CategoryMapper categoryMapper;
    private final SecurityUtil securityUtil;

    @Override
    public ExpenseResponse createExpense(ExpenseRequest request) {
        Long userId = securityUtil.getCurrentUserId();

        // Validate category exists and belongs to user
        categoryMapper.findById(request.getCategoryId())
                .filter(c -> c.getUserId().equals(userId))
                .orElseThrow(() -> new ResourceNotFoundException("Category", request.getCategoryId()));

        Expense expense = Expense.builder()
                .amount(request.getAmount())
                .description(request.getDescription())
                .expenseDate(request.getExpenseDate())
                .categoryId(request.getCategoryId())
                .userId(userId)
                .build();

        expenseMapper.insert(expense);

        return mapToResponse(expenseMapper.findById(expense.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Expense", expense.getId())));
    }

    @Override
    public ExpenseResponse getExpenseById(Long id) {
        Expense expense = expenseMapper.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Expense", id));

        validateOwnership(expense);
        return mapToResponse(expense);
    }

    @Override
    public List<ExpenseResponse> getAllExpenses() {
        Long userId = securityUtil.getCurrentUserId();
        return expenseMapper.findByUserId(userId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<ExpenseResponse> getExpensesByDateRange(LocalDate startDate, LocalDate endDate) {
        Long userId = securityUtil.getCurrentUserId();
        return expenseMapper.findByUserIdAndDateRange(userId, startDate, endDate).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<ExpenseResponse> getExpensesByCategory(Long categoryId) {
        Long userId = securityUtil.getCurrentUserId();
        return expenseMapper.findByUserIdAndCategoryId(userId, categoryId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<ExpenseResponse> getExpensesWithFilters(Long categoryId, LocalDate startDate, LocalDate endDate) {
        Long userId = securityUtil.getCurrentUserId();
        return expenseMapper.findByUserIdWithFilters(userId, categoryId, startDate, endDate).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ExpenseResponse updateExpense(Long id, ExpenseRequest request) {
        Long userId = securityUtil.getCurrentUserId();

        Expense expense = expenseMapper.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Expense", id));

        validateOwnership(expense);

        // Validate category exists and belongs to user
        categoryMapper.findById(request.getCategoryId())
                .filter(c -> c.getUserId().equals(userId))
                .orElseThrow(() -> new ResourceNotFoundException("Category", request.getCategoryId()));

        expense.setAmount(request.getAmount());
        expense.setDescription(request.getDescription());
        expense.setExpenseDate(request.getExpenseDate());
        expense.setCategoryId(request.getCategoryId());

        expenseMapper.update(expense);

        return mapToResponse(expenseMapper.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Expense", id)));
    }

    @Override
    public void deleteExpense(Long id) {
        Expense expense = expenseMapper.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Expense", id));

        validateOwnership(expense);
        expenseMapper.deleteById(id);
    }

    @Override
    public ExpenseSummary getExpenseSummary(LocalDate startDate, LocalDate endDate) {
        Long userId = securityUtil.getCurrentUserId();
        List<Expense> expenses;

        if (startDate != null && endDate != null) {
            expenses = expenseMapper.findByUserIdAndDateRange(userId, startDate, endDate);
        } else {
            expenses = expenseMapper.findByUserId(userId);
        }

        BigDecimal totalAmount = expenses.stream()
                .map(Expense::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Map<String, List<Expense>> groupedByCategory = expenses.stream()
                .collect(Collectors.groupingBy(e -> e.getCategoryName() != null ? e.getCategoryName() : "Uncategorized"));

        List<ExpenseSummary.CategoryTotal> categoryTotals = groupedByCategory.entrySet().stream()
                .map(entry -> ExpenseSummary.CategoryTotal.builder()
                        .categoryName(entry.getKey())
                        .totalAmount(entry.getValue().stream()
                                .map(Expense::getAmount)
                                .reduce(BigDecimal.ZERO, BigDecimal::add))
                        .count(entry.getValue().size())
                        .build())
                .collect(Collectors.toList());

        return ExpenseSummary.builder()
                .totalAmount(totalAmount)
                .totalCount(expenses.size())
                .categoryBreakdown(categoryTotals)
                .build();
    }

    private void validateOwnership(Expense expense) {
        Long userId = securityUtil.getCurrentUserId();
        if (!expense.getUserId().equals(userId)) {
            throw new UnauthorizedException("You don't have permission to access this expense");
        }
    }

    private ExpenseResponse mapToResponse(Expense expense) {
        return ExpenseResponse.builder()
                .id(expense.getId())
                .amount(expense.getAmount())
                .description(expense.getDescription())
                .expenseDate(expense.getExpenseDate())
                .categoryId(expense.getCategoryId())
                .categoryName(expense.getCategoryName())
                .createdAt(expense.getCreatedAt())
                .build();
    }
}

