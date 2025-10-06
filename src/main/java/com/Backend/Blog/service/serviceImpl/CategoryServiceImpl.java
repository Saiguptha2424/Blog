package com.Backend.Blog.service.serviceImpl;

import com.Backend.Blog.exceptions.ResourceNotFoundException;
import com.Backend.Blog.model.Category;
import com.Backend.Blog.payloads.CategoryDto;
import com.Backend.Blog.repository.CategoryRepository;
import com.Backend.Blog.service.CategoryService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
@Service
public class CategoryServiceImpl implements CategoryService {
    @Autowired
    private CategoryRepository categoryRepository;
    @Autowired
    private ModelMapper modelMapper;
    @Override
    public CategoryDto createCategory(CategoryDto categoryDto) {
        Category category=modelMapper.map(categoryDto,Category.class);
        Category saveCategory=categoryRepository.save(category);
        CategoryDto dto=modelMapper.map(saveCategory,CategoryDto.class);
        return dto;
    }

    @Override
    public CategoryDto updateCategory(CategoryDto categoryDto, int id) {
        Category category1=categoryRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("category","id ",id));
        category1.setCategoryDescription(categoryDto.getCategoryDescription());
        category1.setCategoryTitle(categoryDto.getCategoryTitle());
        Category updated=categoryRepository.save(category1);
        CategoryDto dto=modelMapper.map(updated,CategoryDto.class);
        return dto;
    }

    @Override
    public CategoryDto getCategory(int id) {
        Category category=categoryRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("category","id ",id));
        CategoryDto dto=modelMapper.map(category,CategoryDto.class);
        return dto;
    }

    @Override
    public List<CategoryDto> getAllCategory() {
        List<Category> categoryList=categoryRepository.findAll();
        List<CategoryDto> categoryDtoList=categoryList.stream()
                .map((cat)->modelMapper.map(cat,CategoryDto.class))
                .collect(Collectors.toList());

        return categoryDtoList;
    }

    @Override
    public void deleteCategory(int id) {
        Category category=categoryRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("category","id ",id));
        categoryRepository.delete(category);

    }
}
