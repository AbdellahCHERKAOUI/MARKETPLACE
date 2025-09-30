package com.example.marketplace.mapper;

import com.example.marketplace.dto.category.CategoryDtoResponse;
import com.example.marketplace.dto.product.ProductDtoRequest;
import com.example.marketplace.dto.product.ProductDtoResponse;
import com.example.marketplace.entities.Category;
import com.example.marketplace.entities.Product;
import com.example.marketplace.repositories.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ProductMapper {
    @Autowired
    private  CategoryRepository categoryRepository;
    public ProductMapper(CategoryRepository categoryRepository){
        this.categoryRepository=categoryRepository;
    }

    public  Product toEntity(ProductDtoRequest dto) {
        Product product = new Product();
        product.setProductName(dto.getProductName());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setQuantity(dto.getQuantity());
        Category category=categoryRepository.findById(dto.getCategoryId()).
                orElseThrow(()->new RuntimeException("category not found with id "+dto.getCategoryId()));
        product.setCategory(category); // attach the category from DB/service
        return product;
    }

    public  ProductDtoResponse toDto(Product product) {
        ProductDtoResponse dto = new ProductDtoResponse();
        dto.setProductId(product.getId());
        dto.setProductName(product.getProductName());
        dto.setDescription(product.getDescription());
        dto.setPrice(product.getPrice());
        dto.setQuantity(product.getQuantity());
        dto.setCreated_at(product.getCreated_at());
        dto.setUpdated_at(product.getUpdated_at());
        if (product.getCategory() != null) {
            CategoryDtoResponse categoryDto = new CategoryDtoResponse();
            categoryDto.setId(product.getCategory().getId());
            categoryDto.setName(product.getCategory().getName());
            dto.setCategory(categoryDto);
        }

        return dto;
    }
    public List<ProductDtoResponse> toDto(List<Product> products) {
        return products.stream()
                .map(this::toDto)   // map each Product → ProductDtoResponse
                .toList();
    }
}
