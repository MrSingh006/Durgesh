package com.blogApplication.service.impl;

import com.blogApplication.dto.CategoryDto;
import com.blogApplication.entities.Category;
import com.blogApplication.exceptions.ResourceNotFoundException;
import com.blogApplication.mapper.CategoryMapper;
import com.blogApplication.repositories.CategoryRepository;
import com.blogApplication.service.CategoryService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private CategoryRepository categoryRepository;

    @Override
    public CategoryDto createCategory(CategoryDto categoryDto) {
        Category category = CategoryMapper.dtoToCategory(categoryDto);
        Category createdCategory = this.categoryRepository.save(category);
        return CategoryMapper.categoryToDto(createdCategory);
    }

    @Override
    public CategoryDto getSingleCategory(int id) {
        Category singleCategory = this.categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException
                        ("Category", "Id", String.valueOf(id)));
        return CategoryMapper.categoryToDto(singleCategory);
    }

    @Override
    public List<CategoryDto> getAllCategories() {
        List<Category> allCategories = this.categoryRepository.findAll();
        List<CategoryDto> categoryDto = allCategories.stream()
                .map(CategoryMapper::categoryToDto).collect(Collectors.toList());
        return categoryDto;
    }

    @Override
    public CategoryDto updateCategory(CategoryDto categoryDto, int id) {
        Category singleCategory = this.categoryRepository.findById(id)
                .orElseThrow(() -> new
                        ResourceNotFoundException("Category", "Id", String.valueOf(id)));
        singleCategory.setCategoryTitle(categoryDto.getCategoryTitle());
        singleCategory.setCategoryDescription(categoryDto.getCategoryDescription());
        Category updatedCategory = this.categoryRepository.save(singleCategory);
        return CategoryMapper.categoryToDto(updatedCategory);
    }

    @Override
    public void deleteCategory(int id) {
        Category singleCategory = this.categoryRepository.findById(id).orElseThrow(() -> new
                ResourceNotFoundException("Category", "Id", String.valueOf(id)));
        this.categoryRepository.delete(singleCategory);
    }
}
