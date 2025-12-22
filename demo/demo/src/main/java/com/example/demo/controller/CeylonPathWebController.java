package com.example.demo.controller;

import com.example.demo.model.Accommodation;
import com.example.demo.model.Place;
import com.example.demo.model.Restaurant;
import com.example.demo.repository.AccommodationRepository;
import com.example.demo.repository.PlaceRepository;
import com.example.demo.repository.RestaurantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;

@Controller
public class CeylonPathWebController {

    @Autowired
    private AccommodationRepository accommodationRepository;

    @Autowired
    private PlaceRepository placeRepository;

    // 1. Route to show the main Jaffna Page
    @GetMapping("/jaffna")
    public String showJaffnaMain() {
        return "jaffna";
    }

    @GetMapping("/jaffna/accommodations")
    public String showJaffnaAccommodations(Model model) {
        List<Accommodation> jaffnaPlaces = accommodationRepository.findByAccommodationIdBetween(11L, 19L);

        // --- DEBUG SECTION ---
        System.out.println(">>> DEBUG: Database Query Executed");
        System.out.println(">>> Total items found: " + jaffnaPlaces.size());

        if (!jaffnaPlaces.isEmpty()) {
            System.out.println(">>> First Hotel Name: " + jaffnaPlaces.get(0).getAccommodationName());
        } else {
            System.out.println(">>> WARNING: List is EMPTY. Check DB connection.");
        }
        // ---------------------

        model.addAttribute("places", jaffnaPlaces);
        return "jaffna-accommodations";
    }

    // KEEP THIS ONE (It handles the data)
    @GetMapping("/jaffna/destinations")
    public String showJaffnaDestinations(Model model) {
        List<Place> jaffnaPlaces = placeRepository.findByPlaceIdBetween(11L, 19L);
        System.out.println("Destinations Found: " + jaffnaPlaces.size());
        model.addAttribute("destinations", jaffnaPlaces);
        return "jaffna-destinations";
    }
    @Autowired
    private RestaurantRepository restaurantRepository;

    @GetMapping("/jaffna/restaurants")
    public String showJaffnaRestaurants(Model model) {
        // Fetches IDs 11, 12, 13, 14, 15, 16, 17, 18, 19
        List<Restaurant> jaffnaRestaurants = restaurantRepository.findByRestaurantIdBetween(11L, 19L);

        // Debugging to console
        System.out.println("Restaurants Found: " + jaffnaRestaurants.size());

        model.addAttribute("restaurants", jaffnaRestaurants);
        return "jaffna-restaurants";
    }

    /* REMOVE OR COMMENT OUT THE CODE BELOW
       It was causing the "Ambiguous mapping" error
    */
    /*
    @GetMapping("/jaffna/destinations")
    public String showDestinations() {
        return "jaffna-destinations";
    }
    */
}
