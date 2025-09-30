package com.example.marketplace.mapper;

import com.example.marketplace.dto.category.CategoryDtoRequest;
import com.example.marketplace.dto.category.CategoryDtoResponse;
import com.example.marketplace.entities.Category;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper {

    public  CategoryDtoResponse toDto(Category category){
        CategoryDtoResponse categoryDtoResponse=new CategoryDtoResponse();
        categoryDtoResponse.setId(category.getId());
        categoryDtoResponse.setName(category.getName());
     return (categoryDtoResponse);
    }
    public static Category toEntity(CategoryDtoRequest categoryDtoRequest){
        Category category=new Category();
        category.setName(categoryDtoRequest.getName());
     return (category);
    }
}
