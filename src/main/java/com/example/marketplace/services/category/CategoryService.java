package com.example.marketplace.services.category;

import com.example.marketplace.dto.category.CategoryDtoRequest;
import com.example.marketplace.dto.category.CategoryDtoResponse;

import java.util.List;

public interface CategoryService {
    CategoryDtoResponse createCategory(CategoryDtoRequest categoryDtoRequest);
    CategoryDtoResponse updateCategory(int id, CategoryDtoRequest categoryDtoRequest);
    void deleteCategory(int id);
    CategoryDtoResponse getCategoryById(int id);
    List<CategoryDtoResponse> getAllCategories();
}
