package com.expense.tracker.dao;

import com.expense.tracker.model.Category;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Optional;

@Mapper
public interface CategoryMapper {

    void insert(Category category);

    Optional<Category> findById(@Param("id") Long id);

    List<Category> findByUserId(@Param("userId") Long userId);

    void update(Category category);

    void deleteById(@Param("id") Long id);

    boolean existsByNameAndUserId(@Param("name") String name, @Param("userId") Long userId);
}

