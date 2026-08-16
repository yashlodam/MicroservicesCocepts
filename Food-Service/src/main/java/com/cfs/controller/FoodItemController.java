package com.cfs.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.cfs.dto.FoodItemRequest;
import com.cfs.dto.FoodItemResponse;
import com.cfs.service.FoodItemService;

@RestController
@RequestMapping("/api/food-items")
public class FoodItemController {

    private final FoodItemService foodItemService;

    public FoodItemController(FoodItemService foodItemService) {
        this.foodItemService = foodItemService;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<FoodItemResponse> createFoodItem(
            @RequestBody FoodItemRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(foodItemService.createFoodItem(request));
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<List<FoodItemResponse>> getAllFoodItems() {

        return ResponseEntity.ok(
                foodItemService.getAllFoodItems()
        );
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<FoodItemResponse> getFoodItemById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                foodItemService.getFoodItemById(id)
        );
    }
    
    
    @GetMapping("/restaurant/{restaurantId}")
    public ResponseEntity<List<FoodItemResponse>> getFoodItemsByRestaurant(
            @PathVariable Long restaurantId) {

        return ResponseEntity.ok(
                foodItemService.getFoodItemsByRestaurantId(restaurantId)
        );
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<FoodItemResponse> updateFoodItem(
            @PathVariable Long id,
            @RequestBody FoodItemRequest request) {

        return ResponseEntity.ok(
                foodItemService.updateFoodItem(id, request)
        );
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFoodItem(
            @PathVariable Long id) {

        foodItemService.deleteFoodItem(id);

        return ResponseEntity.noContent().build();
    }
}