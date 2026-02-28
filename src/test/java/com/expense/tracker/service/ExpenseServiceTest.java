package com.expense.tracker.service;

import com.expense.tracker.dao.CategoryMapper;
import com.expense.tracker.dao.ExpenseMapper;
import com.expense.tracker.dto.ExpenseRequest;
import com.expense.tracker.dto.ExpenseResponse;
import com.expense.tracker.dto.ExpenseSummary;
import com.expense.tracker.exception.ResourceNotFoundException;
import com.expense.tracker.exception.UnauthorizedException;
import com.expense.tracker.model.Category;
import com.expense.tracker.model.Expense;
import com.expense.tracker.service.impl.ExpenseServiceImpl;
import com.expense.tracker.util.SecurityUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ExpenseServiceTest {

    @Mock
    private ExpenseMapper expenseMapper;

    @Mock
    private CategoryMapper categoryMapper;

    @Mock
    private SecurityUtil securityUtil;

    @InjectMocks
    private ExpenseServiceImpl expenseService;

    private ExpenseRequest expenseRequest;
    private Expense expense;
    private Category category;

    @BeforeEach
    void setUp() {
        expenseRequest = ExpenseRequest.builder()
                .amount(new BigDecimal("50.00"))
                .description("Lunch")
                .expenseDate(LocalDate.of(2026, 2, 27))
                .categoryId(1L)
                .build();

        expense = Expense.builder()
                .id(1L)
                .amount(new BigDecimal("50.00"))
                .description("Lunch")
                .expenseDate(LocalDate.of(2026, 2, 27))
                .categoryId(1L)
                .userId(1L)
                .categoryName("Food")
                .createdAt(LocalDateTime.now())
                .build();

        category = Category.builder()
                .id(1L)
                .name("Food")
                .userId(1L)
                .build();
    }

    @Test
    void createExpense_ShouldCreateAndReturnExpense() {
        when(securityUtil.getCurrentUserId()).thenReturn(1L);
        when(categoryMapper.findById(1L)).thenReturn(Optional.of(category));
        when(expenseMapper.findById(any())).thenReturn(Optional.of(expense));

        ExpenseResponse response = expenseService.createExpense(expenseRequest);

        assertNotNull(response);
        assertEquals(new BigDecimal("50.00"), response.getAmount());
        assertEquals("Lunch", response.getDescription());
        assertEquals("Food", response.getCategoryName());
        verify(expenseMapper).insert(any(Expense.class));
    }

    @Test
    void createExpense_ShouldThrowException_WhenCategoryNotFound() {
        when(securityUtil.getCurrentUserId()).thenReturn(1L);
        when(categoryMapper.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> expenseService.createExpense(expenseRequest));
        verify(expenseMapper, never()).insert(any(Expense.class));
    }

    @Test
    void getExpenseById_ShouldReturnExpense() {
        when(securityUtil.getCurrentUserId()).thenReturn(1L);
        when(expenseMapper.findById(1L)).thenReturn(Optional.of(expense));

        ExpenseResponse response = expenseService.getExpenseById(1L);

        assertNotNull(response);
        assertEquals(1L, response.getId());
    }

    @Test
    void getExpenseById_ShouldThrowException_WhenNotFound() {
        when(expenseMapper.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> expenseService.getExpenseById(1L));
    }

    @Test
    void getExpenseById_ShouldThrowException_WhenNotOwner() {
        when(securityUtil.getCurrentUserId()).thenReturn(2L);
        when(expenseMapper.findById(1L)).thenReturn(Optional.of(expense));

        assertThrows(UnauthorizedException.class, () -> expenseService.getExpenseById(1L));
    }

    @Test
    void getAllExpenses_ShouldReturnList() {
        when(securityUtil.getCurrentUserId()).thenReturn(1L);
        when(expenseMapper.findByUserId(1L)).thenReturn(Arrays.asList(expense));

        List<ExpenseResponse> responses = expenseService.getAllExpenses();

        assertNotNull(responses);
        assertEquals(1, responses.size());
    }

    @Test
    void deleteExpense_ShouldDelete() {
        when(securityUtil.getCurrentUserId()).thenReturn(1L);
        when(expenseMapper.findById(1L)).thenReturn(Optional.of(expense));

        expenseService.deleteExpense(1L);

        verify(expenseMapper).deleteById(1L);
    }

    @Test
    void getExpenseSummary_ShouldReturnSummary() {
        when(securityUtil.getCurrentUserId()).thenReturn(1L);

        Expense expense2 = Expense.builder()
                .id(2L)
                .amount(new BigDecimal("30.00"))
                .description("Coffee")
                .categoryName("Food")
                .userId(1L)
                .build();

        when(expenseMapper.findByUserId(1L)).thenReturn(Arrays.asList(expense, expense2));

        ExpenseSummary summary = expenseService.getExpenseSummary(null, null);

        assertNotNull(summary);
        assertEquals(new BigDecimal("80.00"), summary.getTotalAmount());
        assertEquals(2, summary.getTotalCount());
        assertEquals(1, summary.getCategoryBreakdown().size());
    }
}

