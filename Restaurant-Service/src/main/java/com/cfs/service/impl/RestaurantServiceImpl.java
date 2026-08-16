package com.cfs.service.impl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.cfs.dto.RestaurantDto;
import com.cfs.entity.Restaurant;
import com.cfs.repository.RestaurantRepository;
import com.cfs.service.RestaurantService;

@Service
public class RestaurantServiceImpl implements RestaurantService {

    private final RestaurantRepository restaurantRepository;
    private final ModelMapper modelMapper;

    public RestaurantServiceImpl(
            RestaurantRepository restaurantRepository,
            ModelMapper modelMapper) {

        this.restaurantRepository = restaurantRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public RestaurantDto createRestaurant(RestaurantDto restaurantDto) {

        Restaurant restaurant =
                modelMapper.map(restaurantDto, Restaurant.class);

        Restaurant savedRestaurant =
                restaurantRepository.save(restaurant);

        return modelMapper.map(savedRestaurant, RestaurantDto.class);
    }

    @Override
    public RestaurantDto getRestaurantById(Long id) {

        Restaurant restaurant = restaurantRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Restaurant not found with id: " + id));

        return modelMapper.map(restaurant, RestaurantDto.class);
    }

    @Override
    public List<RestaurantDto> getAllRestaurants() {

        return restaurantRepository.findAll()
                .stream()
                .map(restaurant ->
                        modelMapper.map(restaurant, RestaurantDto.class))
                .toList();
    }

    @Override
    public RestaurantDto updateRestaurant(
            Long id,
            RestaurantDto restaurantDto) {

        Restaurant restaurant = restaurantRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Restaurant not found with id: " + id));

        modelMapper.map(restaurantDto, restaurant);

        Restaurant updatedRestaurant =
                restaurantRepository.save(restaurant);

        return modelMapper.map(updatedRestaurant, RestaurantDto.class);
    }

    @Override
    public void deleteRestaurant(Long id) {

        Restaurant restaurant = restaurantRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Restaurant not found with id: " + id));

        restaurantRepository.delete(restaurant);
    }
    
    @Override
    public List<RestaurantDto> searchRestaurantByName(String name) {

        return restaurantRepository
                .findByNameContainingIgnoreCase(name)
                .stream()
                .map(restaurant ->
                        modelMapper.map(restaurant, RestaurantDto.class))
                .toList();
    }
}