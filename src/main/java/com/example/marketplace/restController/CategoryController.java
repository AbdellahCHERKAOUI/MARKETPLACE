package com.example.marketplace.restController;

import com.example.marketplace.dto.category.CategoryDtoRequest;
import com.example.marketplace.dto.category.CategoryDtoResponse;
import com.example.marketplace.entities.Category;
import com.example.marketplace.services.category.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Category")
public class CategoryController {
    @Autowired
    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService){
        this.categoryService=categoryService;
    }

    @PostMapping("/newCategory")
    public CategoryDtoResponse createCategory(@RequestBody CategoryDtoRequest categoryDtoRequest){
        CategoryDtoResponse createdCategory = categoryService.createCategory(categoryDtoRequest);
        return ResponseEntity.ok(createdCategory).getBody();
    }
    @PutMapping("/updateCategory/{id}")
    public CategoryDtoResponse updateCategory(@PathVariable int id, @RequestBody CategoryDtoRequest categoryDtoRequest){
        CategoryDtoResponse updatedCategory=categoryService.updateCategory(id,categoryDtoRequest);
        return ResponseEntity.ok(updatedCategory).getBody();
    }
    @GetMapping("/getcategoryById/{id}")
    public CategoryDtoResponse getCategoryById(@PathVariable int id){
        CategoryDtoResponse categoryDtoResponse=categoryService.getCategoryById(id);
        return ResponseEntity.ok(categoryDtoResponse).getBody();
    }

    @DeleteMapping("/deleteCategoryById/{id}")
    public ResponseEntity<Void> deleteCategoryById(@PathVariable int id) {
        categoryService.deleteCategory(id);
        return ResponseEntity.noContent().build(); // 204 No Content
    }

    @GetMapping("/getAllCategories")
    public ResponseEntity<List<CategoryDtoResponse>> getAllCategories() {
        List<CategoryDtoResponse> categories = categoryService.getAllCategories();
        return ResponseEntity.ok(categories); // 200 OK with list
    }
}
