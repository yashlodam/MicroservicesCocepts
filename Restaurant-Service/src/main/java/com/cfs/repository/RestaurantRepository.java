package com.cfs.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cfs.entity.Restaurant;

public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {

	
	List<Restaurant> findByName(String name);
	
	 List<Restaurant> findByNameContainingIgnoreCase(String name);
}
