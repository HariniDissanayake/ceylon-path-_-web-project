package com.example.demo.service;

import com.example.demo.model.Restaurant;
import com.example.demo.repository.RestaurantRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RestaurantService {
    private final RestaurantRepository restaurantRepo;

    public RestaurantService(RestaurantRepository restaurantRepo) {
        this.restaurantRepo = restaurantRepo;
    }
    public Restaurant createRestaurant(Restaurant restaurant) {
        return restaurantRepo.save(restaurant);
    }
    public List<Restaurant> getAllRestaurants() {
        return restaurantRepo.findAll();
    }
    public Restaurant getRestaurantById(Long restaurantId) {
        return restaurantRepo.findById(restaurantId).orElseThrow();
    }
    public Restaurant getRestaurantByName(String restaurantName) {
        return restaurantRepo.findByRestaurantName(restaurantName);
    }
    public Restaurant updateRestaurant(Long restaurantId, Restaurant updatedRestaurant) {
        Restaurant existing = getRestaurantById(restaurantId);
        existing.setRestaurantName(updatedRestaurant.getRestaurantName());
        existing.setRestaurantDescription(updatedRestaurant.getRestaurantDescription());
        existing.setRestaurantPhoto(updatedRestaurant.getRestaurantPhoto());
        existing.setRestaurantLink(updatedRestaurant.getRestaurantLink());
        existing.setRestaurantCost(updatedRestaurant.getRestaurantCost());
        return restaurantRepo.save(existing);
    }
    public void deleteRestaurant(Long restaurantId) {
        restaurantRepo.deleteById(restaurantId);
    }


}
