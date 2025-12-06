package com.example.demo.service;

import com.example.demo.model.RestaurantSelect;
import com.example.demo.repository.RestaurantSelectRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RestaurantSelectService {
    private final RestaurantSelectRepository restaurantSelectRepository;

    public RestaurantSelectService(RestaurantSelectRepository restaurantSelectRepository) {
        this.restaurantSelectRepository = restaurantSelectRepository;
    }
    public RestaurantSelect createRestaurantSelect(RestaurantSelect restaurantSelect) {
        return restaurantSelectRepository.save(restaurantSelect);
    }
    public List<RestaurantSelect> getAllRestaurantSelects() {
        return restaurantSelectRepository.findAll();
    }
    public Optional<RestaurantSelect> getRestaurantSelectById(Long id) {
        return restaurantSelectRepository.findById(id);
    }
    public RestaurantSelect updateRestaurantSelect(Long id, RestaurantSelect updated) {
        return restaurantSelectRepository.findById(id)
                .map(existing -> {
                    existing.setCameTime(updated.getCameTime());
                    existing.setEndTime(updated.getEndTime());
                    existing.setTotalSpendTime(updated.getTotalSpendTime());
                    existing.setCost(updated.getCost());
                    existing.setPhase(updated.getPhase());
                    existing.setRestaurant(updated.getRestaurant());
                    return restaurantSelectRepository.save(existing);
                })
                .orElse(null);
    }
    public void deleteRestaurantSelect(Long id) {
        restaurantSelectRepository.deleteById(id);
    }

}
