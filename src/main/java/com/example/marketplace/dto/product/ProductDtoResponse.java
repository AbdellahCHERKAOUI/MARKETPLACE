package com.example.marketplace.dto.product;

import com.example.marketplace.dto.category.CategoryDtoResponse;
import lombok.Data;

import java.time.LocalDateTime;
@Data
public class ProductDtoResponse {
    private Long productId;
    private String productName;
    private String description;
    private Double price;
    private Long quantity;
    private LocalDateTime created_at;
    private LocalDateTime updated_at;
    private CategoryDtoResponse category;
}
