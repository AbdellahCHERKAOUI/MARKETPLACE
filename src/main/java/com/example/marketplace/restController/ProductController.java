package com.example.marketplace.restController;

import com.example.marketplace.dto.product.ProductDtoRequest;
import com.example.marketplace.dto.product.ProductDtoResponse;
import com.example.marketplace.entities.Product;
import com.example.marketplace.services.product.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {
    @Autowired
    private ProductService productService;
    public ProductController(ProductService productService){
        this.productService=productService;
    }
    @PostMapping("/createProduct")
    public ProductDtoResponse createProduct(@RequestBody ProductDtoRequest productDtoRequest){
        ProductDtoResponse productDtoResponse=productService.createProduct(productDtoRequest);
        return ResponseEntity.ok(productDtoResponse).getBody();
    }
    @PutMapping("/updateProduct/{id}")
    public ProductDtoResponse updateProduct(@PathVariable Long id,@RequestBody ProductDtoRequest productDtoRequest){
        ProductDtoResponse productDtoResponse=productService.updateProduct(id,productDtoRequest);
    return ResponseEntity.ok(productDtoResponse).getBody();
    }
    @DeleteMapping("/deleteProduct/{id}")
    public  void deleteProduct(@PathVariable long id){
        productService.deleteProduct(id);
    }
    @GetMapping("/getProductById/{id}")
    public ResponseEntity <ProductDtoResponse> getProductById(@PathVariable Long id){
        ProductDtoResponse productDtoResponse=productService.getProductById(id);
        return ResponseEntity.ok(productDtoResponse);
    }
    @GetMapping("/getAllProducts")
    public ResponseEntity<List<ProductDtoResponse>> getAllProduct(){
        List<ProductDtoResponse>productDtoResponses=productService.getAllProducts();
        return ResponseEntity.ok(productDtoResponses);
    }
    @GetMapping("/getAllProductsByCategoryName/{categoryName}")
    public ResponseEntity<List<ProductDtoResponse>> gelAllProductsByCategoryName(@PathVariable String categoryName){
        List<ProductDtoResponse>productDtoResponses=productService.getProductsByCategoryName(categoryName);
        return ResponseEntity.ok(productDtoResponses);
    }
}
