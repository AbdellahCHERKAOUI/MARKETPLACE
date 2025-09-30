package com.example.marketplace.dto.product;


import lombok.Data;
import java.time.LocalDateTime;
@Data
public class ProductDtoRequest {
    private String productName;
    private String description;
    private Double price;
    private Long quantity;
    private LocalDateTime created_at;
    private LocalDateTime updated_at;
    private int categoryId;
}
