package com.example.demo.service;

import com.example.demo.model.Phase; // Import Phase
import com.example.demo.model.Restaurant;
import com.example.demo.repository.PhaseRepository; // Import PhaseRepository
import com.example.demo.repository.RestaurantRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RestaurantService {
    private final RestaurantRepository restaurantRepo;
    private final PhaseRepository phaseRepo; // 1. Add PhaseRepository

    // 2. Inject both repositories
    public RestaurantService(RestaurantRepository restaurantRepo, PhaseRepository phaseRepo) {
        this.restaurantRepo = restaurantRepo;
        this.phaseRepo = phaseRepo;
    }

    public Restaurant createRestaurant(Restaurant restaurant) {
        // 3. Link Phase if present
        if (restaurant.getPhase() != null && restaurant.getPhase().getPhaseId() != null) {
            Phase phase = phaseRepo.findById(restaurant.getPhase().getPhaseId())
                    .orElseThrow(() -> new RuntimeException("Phase not found"));
            restaurant.setPhase(phase);
        }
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
        existing.setRestaurantphoto(updatedRestaurant.getRestaurantphoto());
        existing.setRestaurantLink(updatedRestaurant.getRestaurantLink());
        existing.setRestaurantCost(updatedRestaurant.getRestaurantCost());

        // 4. Update Phase relationship
        if (updatedRestaurant.getPhase() != null && updatedRestaurant.getPhase().getPhaseId() != null) {
            Phase phase = phaseRepo.findById(updatedRestaurant.getPhase().getPhaseId())
                    .orElseThrow(() -> new RuntimeException("Phase not found"));
            existing.setPhase(phase);
        } else {
            existing.setPhase(null);
        }

        return restaurantRepo.save(existing);
    }

    public void deleteRestaurant(Long restaurantId) {
        restaurantRepo.deleteById(restaurantId);
    }

    public long getRestaurantsCount() {
        return restaurantRepo.count();
    }
}