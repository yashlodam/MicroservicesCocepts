package com.cfs.service.external;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.cfs.dto.RestaurantDto;

@FeignClient(name = "RESTAURANT-SERVICE")
public interface RestaurantService {

    @GetMapping("/api/restaurants/{restaurantId}")
    RestaurantDto getById(@PathVariable("restaurantId") Long restaurantId);

    @GetMapping("/api/restaurants")
    List<RestaurantDto> getAll();
    
    
}