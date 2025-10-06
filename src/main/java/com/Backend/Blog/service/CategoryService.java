package com.Backend.Blog.service;

import com.Backend.Blog.payloads.CategoryDto;

import java.util.List;

public interface CategoryService {
    CategoryDto createCategory(CategoryDto categoryDto);

    CategoryDto updateCategory(CategoryDto categoryDto,int id);

    CategoryDto getCategory(int id);

    List<CategoryDto> getAllCategory();

    void deleteCategory(int id);
}
