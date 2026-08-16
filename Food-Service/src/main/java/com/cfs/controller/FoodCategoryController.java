package com.cfs.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.cfs.dto.FoodCategoryRequest;
import com.cfs.dto.FoodCategoryResponse;
import com.cfs.service.FoodCategoryService;

@RestController
@RequestMapping("/api/categories")
public class FoodCategoryController {

    private final FoodCategoryService foodCategoryService;

    public FoodCategoryController(FoodCategoryService foodCategoryService) {
        this.foodCategoryService = foodCategoryService;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<FoodCategoryResponse> createCategory(
            @RequestBody FoodCategoryRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(foodCategoryService.createCategory(request));
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<List<FoodCategoryResponse>> getAllCategories() {

        return ResponseEntity.ok(
                foodCategoryService.getAllCategories()
        );
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<FoodCategoryResponse> getCategoryById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                foodCategoryService.getCategoryById(id)
        );
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<FoodCategoryResponse> updateCategory(
            @PathVariable Long id,
            @RequestBody FoodCategoryRequest request) {

        return ResponseEntity.ok(
                foodCategoryService.updateCategory(id, request)
        );
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(
            @PathVariable Long id) {

        foodCategoryService.deleteCategory(id);

        return ResponseEntity.noContent().build();
    }
}