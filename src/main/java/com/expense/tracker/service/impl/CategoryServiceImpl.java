package com.expense.tracker.service.impl;

import com.expense.tracker.dao.CategoryMapper;
import com.expense.tracker.dto.CategoryRequest;
import com.expense.tracker.dto.CategoryResponse;
import com.expense.tracker.exception.DuplicateResourceException;
import com.expense.tracker.exception.ResourceNotFoundException;
import com.expense.tracker.exception.UnauthorizedException;
import com.expense.tracker.model.Category;
import com.expense.tracker.service.CategoryService;
import com.expense.tracker.util.SecurityUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryMapper categoryMapper;
    private final SecurityUtil securityUtil;

    @Override
    public CategoryResponse createCategory(CategoryRequest request) {
        Long userId = securityUtil.getCurrentUserId();

        if (categoryMapper.existsByNameAndUserId(request.getName(), userId)) {
            throw new DuplicateResourceException("Category already exists: " + request.getName());
        }

        Category category = Category.builder()
                .name(request.getName())
                .description(request.getDescription())
                .userId(userId)
                .build();

        categoryMapper.insert(category);

        return mapToResponse(categoryMapper.findById(category.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Category", category.getId())));
    }

    @Override
    public CategoryResponse getCategoryById(Long id) {
        Category category = categoryMapper.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category", id));

        validateOwnership(category);
        return mapToResponse(category);
    }

    @Override
    public List<CategoryResponse> getAllCategories() {
        Long userId = securityUtil.getCurrentUserId();
        return categoryMapper.findByUserId(userId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public CategoryResponse updateCategory(Long id, CategoryRequest request) {
        Category category = categoryMapper.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category", id));

        validateOwnership(category);

        category.setName(request.getName());
        category.setDescription(request.getDescription());
        categoryMapper.update(category);

        return mapToResponse(categoryMapper.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category", id)));
    }

    @Override
    public void deleteCategory(Long id) {
        Category category = categoryMapper.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category", id));

        validateOwnership(category);
        categoryMapper.deleteById(id);
    }

    private void validateOwnership(Category category) {
        Long userId = securityUtil.getCurrentUserId();
        if (!category.getUserId().equals(userId)) {
            throw new UnauthorizedException("You don't have permission to access this category");
        }
    }

    private CategoryResponse mapToResponse(Category category) {
        return CategoryResponse.builder()
                .id(category.getId())
                .name(category.getName())
                .description(category.getDescription())
                .createdAt(category.getCreatedAt())
                .build();
    }
}

