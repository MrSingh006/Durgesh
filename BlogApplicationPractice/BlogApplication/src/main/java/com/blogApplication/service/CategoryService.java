package com.blogApplication.service;

import com.blogApplication.dto.CategoryDto;

import java.util.List;

public interface CategoryService {

    CategoryDto createCategory(CategoryDto categoryDto);
    CategoryDto getSingleCategory(int id);
    List<CategoryDto> getAllCategories();
    CategoryDto updateCategory(CategoryDto categoryDto,int id);
    void deleteCategory(int id);
}
