package com.example.demo.controller;

import com.example.demo.service.AccommodationService;
import com.example.demo.service.PlaceService;
import com.example.demo.service.RestaurantService;
import com.example.demo.service.UserService; // Make sure this is imported
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class DashboardController {

    private final PlaceService placeService;
    private final AccommodationService accommodationService;
    private final RestaurantService restaurantService;
    private final UserService userService; // Added UserService field

    // Constructor Injection: Spring will automatically inject all these services
    public DashboardController(PlaceService placeService,
                               AccommodationService accommodationService,
                               RestaurantService restaurantService,
                               UserService userService) { // Added to constructor
        this.placeService = placeService;
        this.accommodationService = accommodationService;
        this.restaurantService = restaurantService;
        this.userService = userService;
    }

    @GetMapping("/dashboard")
    public String showDashboard(Model model) {
        // Fetch counts from respective services
        model.addAttribute("placesCount", placeService.getPlacesCount());
        model.addAttribute("accCount", accommodationService.getAccommodationsCount());
        model.addAttribute("restCount", restaurantService.getRestaurantsCount());

        // Fetch count from UserService
        model.addAttribute("userCount", userService.getUserCount());

        // Returns the dashboard.html file from your templates folder
        return "dashboard";
    }
}