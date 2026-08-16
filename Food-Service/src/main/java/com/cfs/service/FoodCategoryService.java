package com.cfs.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.cfs.dto.FoodCategoryRequest;
import com.cfs.dto.FoodCategoryResponse;
import com.cfs.entity.FoodCategory;
import com.cfs.repository.FoodCategoryRepo;

@Service
public class FoodCategoryService {

    private final FoodCategoryRepo foodCategoryRepository;

    public FoodCategoryService(FoodCategoryRepo foodCategoryRepository) {
        this.foodCategoryRepository = foodCategoryRepository;
    }

    // CREATE
    public FoodCategoryResponse createCategory(FoodCategoryRequest request) {

        FoodCategory category = new FoodCategory();

        category.setName(request.getName());
        category.setDescription(request.getDescription());

        FoodCategory savedCategory = foodCategoryRepository.save(category);

        return mapToResponse(savedCategory);
    }

    // GET ALL
    public List<FoodCategoryResponse> getAllCategories() {

        return foodCategoryRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // GET BY ID
    public FoodCategoryResponse getCategoryById(Long id) {

        FoodCategory category = foodCategoryRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Food category not found with id: " + id)
                );

        return mapToResponse(category);
    }

    // UPDATE
    public FoodCategoryResponse updateCategory(
            Long id,
            FoodCategoryRequest request) {

        FoodCategory category = foodCategoryRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Food category not found with id: " + id)
                );

        category.setName(request.getName());
        category.setDescription(request.getDescription());

        FoodCategory updatedCategory =
                foodCategoryRepository.save(category);

        return mapToResponse(updatedCategory);
    }

    // DELETE
    public void deleteCategory(Long id) {

        FoodCategory category = foodCategoryRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Food category not found with id: " + id)
                );

        foodCategoryRepository.delete(category);
    }

    // ENTITY → DTO
    private FoodCategoryResponse mapToResponse(FoodCategory category) {

        return new FoodCategoryResponse(
                category.getId(),
                category.getName(),
                category.getDescription()
        );
    }
}