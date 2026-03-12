package com.blogApplication.mapper;

import com.blogApplication.dto.CategoryDto;
import com.blogApplication.entities.Category;

public class CategoryMapper {

    public static CategoryDto categoryToDto(Category category)
    {
        CategoryDto categoryDto = new CategoryDto();
        categoryDto.setCategoryTitle(category.getCategoryTitle());
        categoryDto.setCategoryDescription(category.getCategoryDescription());
        return categoryDto;
    }

    public static Category dtoToCategory(CategoryDto categoryDto)
    {
        Category category = new Category();
        category.setCategoryTitle(categoryDto.getCategoryTitle());
        category.setCategoryDescription(categoryDto.getCategoryDescription());
        return category;
    }
}
