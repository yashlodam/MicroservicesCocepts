package com.cfs.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.cfs.dto.FoodItemRequest;
import com.cfs.dto.FoodItemResponse;
import com.cfs.dto.RestaurantDto;
import com.cfs.entity.FoodCategory;
import com.cfs.entity.FoodItem;
import com.cfs.repository.FoodCategoryRepo;
import com.cfs.repository.FoodItemRepo;
import com.cfs.service.external.RestaurantService;

@Service
public class FoodItemService {

    private final FoodItemRepo foodItemRepository;
    private final FoodCategoryRepo foodCategoryRepository;
    
    @Autowired
    private RestaurantService restaurantService;
    
    @Autowired
    private RestTemplate restTemplate;

    public FoodItemService(
            FoodItemRepo foodItemRepository,
            FoodCategoryRepo foodCategoryRepository) {

        this.foodItemRepository = foodItemRepository;
        this.foodCategoryRepository = foodCategoryRepository;
    }

    // CREATE
    public FoodItemResponse createFoodItem(FoodItemRequest request) {

        FoodCategory category =
                foodCategoryRepository.findById(request.getFoodCategoryId())
                .orElseThrow(() ->
                    new RuntimeException(
                        "Food category not found with id: "
                        + request.getFoodCategoryId()
                    )
                );

        FoodItem foodItem = new FoodItem();

        foodItem.setTitle(request.getTitle());
        foodItem.setDescription(request.getDescription());
        foodItem.setRestaurantId(request.getRestaurantId());
        foodItem.setQuantity(request.getQuantity());
        foodItem.setOutOfStock(request.isOutOfStock());
        foodItem.setFoodType(request.getFoodType());

        // Set relationship
        foodItem.setFoodCategory(category);

        FoodItem savedItem = foodItemRepository.save(foodItem);

        return mapToResponse(savedItem);
    }

    // GET ALL
    public List<FoodItemResponse> getAllFoodItems() {

        return foodItemRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // GET BY ID
    public FoodItemResponse getFoodItemById(Long id) {

        FoodItem foodItem = foodItemRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException(
                        "Food item not found with id: " + id
                    )
                );
        
//        // call karenge restaurant service to get restaurant data
//        
//        // restaurant service ka url
//        
//        String retaurantServiceUrl = "http://localhost:8082/api/restaurants/"+foodItem.getRestaurantId();
//        
//        // calling another service
//       RestaurantDto dto =  restTemplate.getForObject(retaurantServiceUrl,RestaurantDto.class);
//        

        FoodItemResponse re =  mapToResponse(foodItem);
        RestaurantDto dto = restaurantService.getById(foodItem.getRestaurantId());
        re.setRestaurantDto(dto);
        
        return re;
    }
    
    public List<FoodItemResponse> getFoodItemsByRestaurantId(Long restaurantId) {

        List<FoodItem> foodItems =
                foodItemRepository.findByRestaurantId(restaurantId);

        return foodItems.stream()
                .map(this::mapToResponse)
                .toList();
    }

    // UPDATE
    public FoodItemResponse updateFoodItem(
            Long id,
            FoodItemRequest request) {

        FoodItem foodItem = foodItemRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException(
                        "Food item not found with id: " + id
                    )
                );

        FoodCategory category =
                foodCategoryRepository.findById(request.getFoodCategoryId())
                .orElseThrow(() ->
                    new RuntimeException(
                        "Food category not found with id: "
                        + request.getFoodCategoryId()
                    )
                );

        foodItem.setTitle(request.getTitle());
        foodItem.setDescription(request.getDescription());
        foodItem.setRestaurantId(request.getRestaurantId());
        foodItem.setQuantity(request.getQuantity());
        foodItem.setOutOfStock(request.isOutOfStock());
        foodItem.setFoodType(request.getFoodType());

        // Update relationship
        foodItem.setFoodCategory(category);

        FoodItem updatedItem =
                foodItemRepository.save(foodItem);

        return mapToResponse(updatedItem);
    }

    // DELETE
    public void deleteFoodItem(Long id) {

        FoodItem foodItem = foodItemRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException(
                        "Food item not found with id: " + id
                    )
                );

        foodItemRepository.delete(foodItem);
    }

    // ENTITY → DTO
    private FoodItemResponse mapToResponse(FoodItem foodItem) {

        FoodCategory category = foodItem.getFoodCategory();

        return new FoodItemResponse(
                foodItem.getId(),
                foodItem.getTitle(),
                foodItem.getDescription(),
                foodItem.getRestaurantId(),
                foodItem.getQuantity(),
                foodItem.isOutOfStock(),
                foodItem.getFoodType(),
                category != null ? category.getId() : null,
                category != null ? category.getName() : null
        );
    }
}