package com.example.marketplace.services.product;

import com.example.marketplace.dto.product.ProductDtoRequest;
import com.example.marketplace.dto.product.ProductDtoResponse;

import java.util.List;

public interface ProductService {
    ProductDtoResponse createProduct(ProductDtoRequest productDtoRequest);
    ProductDtoResponse updateProduct(Long id, ProductDtoRequest productDtoRequest);
    void deleteProduct(Long id);
    ProductDtoResponse getProductById(Long id);
    List<ProductDtoResponse> getAllProducts();
    List<ProductDtoResponse> getProductsByCategoryName(String categoryName);
}
