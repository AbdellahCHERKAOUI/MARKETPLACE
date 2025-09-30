package com.example.marketplace.services.product;

import com.example.marketplace.dto.product.ProductDtoRequest;
import com.example.marketplace.dto.product.ProductDtoResponse;
import com.example.marketplace.entities.Category;
import com.example.marketplace.entities.Product;
import com.example.marketplace.exceptions.ResourceNotFoundException;
import com.example.marketplace.mapper.ProductMapper;
import com.example.marketplace.repositories.CategoryRepository;
import com.example.marketplace.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ProductServiceImpl implements ProductService{
    @Autowired
    private final ProductRepository productRepository;
    @Autowired
    private final CategoryRepository categoryRepository;
    @Autowired
    private final ProductMapper productMapper;

    public ProductServiceImpl(ProductRepository productRepository,ProductMapper productMapper, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository=categoryRepository;
        this.productMapper=productMapper;
    }

    @Override
    public ProductDtoResponse createProduct(ProductDtoRequest productDtoRequest) {
        Product product = productMapper.toEntity(productDtoRequest);
        Product savedProduct=productRepository.save(product);
        return productMapper.toDto(savedProduct);
    }

    @Override
    public ProductDtoResponse updateProduct(Long id, ProductDtoRequest productDtoRequest) {
        Product product=productRepository.findById(id)
                .orElseThrow(()->new RuntimeException("product not found with id "+id));
        product.setProductName(productDtoRequest.getProductName());
        product.setDescription(productDtoRequest.getDescription());
        product.setQuantity(productDtoRequest.getQuantity());
        product.setPrice(productDtoRequest.getPrice());
        if(productDtoRequest.getCategoryId() > 0){
            Category category=categoryRepository.findById(productDtoRequest.getCategoryId())
                    .orElseThrow(()->new RuntimeException("category not found with id "+productDtoRequest.getCategoryId()));
            product.setCategory(category);
        }
        Product updatedProduct=productRepository.save(product);
        return productMapper.toDto(updatedProduct);
    }

    @Override
    public void deleteProduct(Long id) {
        Product product=productRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("product",id));
        productRepository.delete(product);
    }

    @Override
    public ProductDtoResponse getProductById(Long id) {
        Product product=productRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("product",id));
        ProductDtoResponse productDtoResponse=productMapper.toDto(product);
        return productDtoResponse;
    }

    @Override
    public List<ProductDtoResponse> getAllProducts() {
        List<Product> products=productRepository.findAll();
        List<ProductDtoResponse> productDtoResponses=productMapper.toDto(products);
        return productDtoResponses;
    }

    @Override
    public List<ProductDtoResponse> getProductsByCategoryName(String categoryName) {
        List<Product>products=productRepository.findProductByCategory_Name(categoryName);
        List<ProductDtoResponse>productDtoResponses=productMapper.toDto(products);
        return productDtoResponses;
    }
}
