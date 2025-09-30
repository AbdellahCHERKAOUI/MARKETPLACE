package com.example.marketplace.services.category;

import com.example.marketplace.dto.category.CategoryDtoRequest;
import com.example.marketplace.dto.category.CategoryDtoResponse;
import com.example.marketplace.entities.Category;
import com.example.marketplace.mapper.CategoryMapper;
import com.example.marketplace.repositories.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryServiceImpl implements CategoryService {
    @Autowired
    private final CategoryRepository categoryRepository;
    @Autowired
    private final CategoryMapper categoryMapper;

    public CategoryServiceImpl (CategoryMapper categoryMapper,CategoryRepository categoryRepository){
        this.categoryMapper=categoryMapper;
        this.categoryRepository=categoryRepository;
    }
    @Override
    public CategoryDtoResponse createCategory(CategoryDtoRequest categoryDtoRequest) {
        Category category= categoryMapper.toEntity(categoryDtoRequest);
        Category savedCategory=categoryRepository.save(category);
        return categoryMapper.toDto(savedCategory);
    }

    @Override
    public CategoryDtoResponse updateCategory(int id, CategoryDtoRequest categoryDtoRequest) {
        Category category=categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("category not found with id: " + id));
        category.setName(categoryDtoRequest.getName());
        Category newCategory=categoryRepository.save(category);
        return categoryMapper.toDto(newCategory);
    }

    @Override
    public void deleteCategory(int id) {
     Category category=categoryRepository.findById(id)
             .orElseThrow(()->new RuntimeException("category not found with  id "+id));
     categoryRepository.delete(category);
    }

    @Override
    public CategoryDtoResponse getCategoryById(int id) {
        Category category=categoryRepository.findById(id)
                .orElseThrow(()->new RuntimeException("category not found with id"+id));
        return categoryMapper.toDto(category);
    }

    @Override
    public List<CategoryDtoResponse> getAllCategories() {
        List<Category> categories=categoryRepository.findAll();
        return categories.stream()
                .map(categoryMapper::toDto)
                .collect(Collectors.toList());
    }
}
