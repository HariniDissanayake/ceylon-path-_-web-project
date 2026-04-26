package com.example.demo.controller;

import com.example.demo.model.Restaurant;
import com.example.demo.service.PhaseService;
import com.example.demo.service.RestaurantService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/restaurant")
public class RestaurantWebController {

    private final RestaurantService restaurantService;
    private final PhaseService phaseService;

    public RestaurantWebController(RestaurantService restaurantService, PhaseService phaseService) {
        this.restaurantService = restaurantService;
        this.phaseService = phaseService;
    }

    // LIST ALL RESTAURANTS
    @GetMapping("")
    public String listRestaurants(Model model) {
        model.addAttribute("restaurants", restaurantService.getAllRestaurants());
        return "list-restaurants";
    }

    // SHOW ADD FORM
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("restaurant", new Restaurant());
        model.addAttribute("phases", phaseService.getAllPhases()); // Required for dropdown
        return "add-restaurant";
    }

    // SAVE NEW RESTAURANT
    @PostMapping("/save")
    public String saveRestaurant(@ModelAttribute("restaurant") Restaurant restaurant) {
        restaurantService.createRestaurant(restaurant);
        return "redirect:/admin/restaurant";
    }

    // SHOW EDIT FORM
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("restaurant", restaurantService.getRestaurantById(id));
        model.addAttribute("phases", phaseService.getAllPhases()); // Required for dropdown
        return "edit-restaurant";
    }

    // PROCESS UPDATE
    @PostMapping("/update/{id}")
    public String updateRestaurant(@PathVariable Long id, @ModelAttribute("restaurant") Restaurant restaurant) {
        restaurantService.updateRestaurant(id, restaurant);
        return "redirect:/admin/restaurant";
    }

    // DELETE RESTAURANT
    @GetMapping("/delete/{id}")
    public String deleteRestaurant(@PathVariable Long id) {
        restaurantService.deleteRestaurant(id);
        return "redirect:/admin/restaurant";
    }
}