package com.cfs.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cfs.entity.FoodCategory;

public interface FoodCategoryRepo extends JpaRepository<FoodCategory, Long>{

	
}
