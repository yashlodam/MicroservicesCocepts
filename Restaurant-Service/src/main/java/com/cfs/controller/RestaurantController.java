package com.cfs.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.cfs.dto.RestaurantDto;
import com.cfs.service.RestaurantService;

@RestController
@RequestMapping("/api/restaurants")
public class RestaurantController {

    private final RestaurantService restaurantService;

    public RestaurantController(RestaurantService restaurantService) {
        this.restaurantService = restaurantService;
    }

    // Create Restaurant
    @PostMapping
    public ResponseEntity<RestaurantDto> createRestaurant(
            @RequestBody RestaurantDto restaurantDto) {

        RestaurantDto createdRestaurant =
                restaurantService.createRestaurant(restaurantDto);

        return new ResponseEntity<>(
                createdRestaurant,
                HttpStatus.CREATED
        );
    }

    // Get Restaurant by ID
    @GetMapping("/{id}")
    public ResponseEntity<RestaurantDto> getRestaurantById(
            @PathVariable Long id) {

        RestaurantDto restaurant =
                restaurantService.getRestaurantById(id);

        return ResponseEntity.ok(restaurant);
    }

    // Get All Restaurants
    @GetMapping
    public ResponseEntity<List<RestaurantDto>> getAllRestaurants() {

        List<RestaurantDto> restaurants =
                restaurantService.getAllRestaurants();

        return ResponseEntity.ok(restaurants);
    }

    // Update Restaurant
    @PutMapping("/{id}")
    public ResponseEntity<RestaurantDto> updateRestaurant(
            @PathVariable Long id,
            @RequestBody RestaurantDto restaurantDto) {

        RestaurantDto updatedRestaurant =
                restaurantService.updateRestaurant(id, restaurantDto);

        return ResponseEntity.ok(updatedRestaurant);
    }
    
    
    @GetMapping("/search")
    public ResponseEntity<List<RestaurantDto>> searchRestaurantByName(
            @RequestParam String name) {

        List<RestaurantDto> restaurants =
                restaurantService.searchRestaurantByName(name);

        return ResponseEntity.ok(restaurants);
    }

    // Delete Restaurant
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRestaurant(
            @PathVariable Long id) {

        restaurantService.deleteRestaurant(id);

        return ResponseEntity.noContent().build();
    }
}