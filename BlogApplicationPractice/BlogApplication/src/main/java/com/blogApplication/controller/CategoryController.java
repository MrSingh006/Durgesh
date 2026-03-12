package com.blogApplication.controller;

import com.blogApplication.dto.CategoryDto;
import com.blogApplication.dto.ResponseDto;
import com.blogApplication.service.CategoryService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping(value = "/category",produces = {MediaType.APPLICATION_JSON_VALUE})
public class CategoryController {

    private CategoryService categoryService;

    @PostMapping("/")
    public ResponseEntity<CategoryDto> creteCategory(@Valid @RequestBody CategoryDto categoryDto)
    {
        CategoryDto createdCategory = this.categoryService.createCategory(categoryDto);
        return new ResponseEntity<CategoryDto>(createdCategory, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoryDto> getSingleCategory(@PathVariable("id") int id)
    {
        CategoryDto singleCategory = this.categoryService.getSingleCategory(id);
        return new ResponseEntity<CategoryDto>(singleCategory, HttpStatus.OK);
    }

    @GetMapping("/")
    public ResponseEntity<List<CategoryDto>> getAllCategories()
    {
        List<CategoryDto> allCategories = this.categoryService.getAllCategories();
        return new ResponseEntity<List<CategoryDto>>(allCategories, HttpStatus.OK);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<CategoryDto> updateCategory(@Valid @RequestBody CategoryDto categoryDto,@PathVariable("id") int id)
    {
        CategoryDto updatedCategories = this.categoryService.updateCategory(categoryDto,id);
        return new ResponseEntity<CategoryDto>(updatedCategories, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseDto> deleteCategory(@PathVariable("id") int id)
    {
        this.categoryService.deleteCategory(id);
        return new ResponseEntity<ResponseDto>(new ResponseDto("Category deleted successfully !!"), HttpStatus.OK);
    }

}
