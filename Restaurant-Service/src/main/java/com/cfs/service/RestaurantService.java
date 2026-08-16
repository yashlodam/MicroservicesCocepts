package com.cfs.service;

import java.util.List;

import com.cfs.dto.RestaurantDto;

public interface RestaurantService {

    RestaurantDto createRestaurant(RestaurantDto restaurantDto);

    RestaurantDto getRestaurantById(Long id);

    List<RestaurantDto> getAllRestaurants();

    List<RestaurantDto> searchRestaurantByName(String name);

    RestaurantDto updateRestaurant(Long id, RestaurantDto restaurantDto);

    void deleteRestaurant(Long id);
}