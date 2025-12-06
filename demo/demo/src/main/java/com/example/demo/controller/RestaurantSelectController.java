package com.example.demo.controller;

import com.example.demo.model.RestaurantSelect;
import com.example.demo.service.RestaurantSelectService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/restaurant-selects")
@CrossOrigin(origins = "*")

public class RestaurantSelectController {
    private final RestaurantSelectService restaurantSelectService;

    public RestaurantSelectController(RestaurantSelectService restaurantSelectService) {
        this.restaurantSelectService = restaurantSelectService;
    }
    @PostMapping
    public RestaurantSelect createRestaurantSelect(@RequestBody RestaurantSelect restaurantSelect) {
        return restaurantSelectService.createRestaurantSelect(restaurantSelect);
    }
    @GetMapping
    public List<RestaurantSelect> getAllRestaurantSelects() {
        return restaurantSelectService.getAllRestaurantSelects();
    }
    @GetMapping("/{id}")
    public Optional<RestaurantSelect> getRestaurantSelectById(@PathVariable Long id) {
        return restaurantSelectService.getRestaurantSelectById(id);
    }
    @PutMapping("/{id}")
    public RestaurantSelect updateRestaurantSelect(@PathVariable Long id, @RequestBody RestaurantSelect updated) {
        return restaurantSelectService.updateRestaurantSelect(id, updated);
    }
    @DeleteMapping("/{id}")
    public void deleteRestaurantSelect(@PathVariable Long id) {
        restaurantSelectService.deleteRestaurantSelect(id);
    }

}
