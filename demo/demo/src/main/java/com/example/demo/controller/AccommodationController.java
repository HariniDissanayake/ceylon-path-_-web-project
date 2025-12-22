package com.example.demo.controller;

import com.example.demo.model.Accommodation;
import com.example.demo.service.AccommodationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accommodations")
public class AccommodationController {

    private final AccommodationService accommodationService;

    public AccommodationController(AccommodationService accommodationService) {
        this.accommodationService = accommodationService;
    }

    // Create a new accommodation
    @PostMapping
    public Accommodation createAccommodation(@RequestBody Accommodation accommodation) {
        return accommodationService.createAccommodation(accommodation);
    }

    // Get all accommodations
    @GetMapping
    public List<Accommodation> getAllAccommodations() {
        return accommodationService.getAllAccommodations();
    }

    // Get accommodation by ID
    @GetMapping("/{accommodationId}")
    public Accommodation getAccommodationById(@PathVariable Long accommodationId) {
        return accommodationService.getAccommodationById(accommodationId);
    }

    // Get accommodation by name
    @GetMapping("/name/{accommodationName}")
    public Accommodation getAccommodationByName(@PathVariable String accommodationName) {
        return accommodationService.getAccommodationByName(accommodationName);
    }

    // Update accommodation by ID
    @PutMapping("/{accommodationId}")
    public Accommodation updateAccommodation(
            @PathVariable Long accommodationId,
            @RequestBody Accommodation accommodation) {
        return accommodationService.updateAccommodation(accommodationId, accommodation);
    }

    // Delete accommodation by ID
    @DeleteMapping("/{accommodationId}")
    public String deleteAccommodation(@PathVariable Long accommodationId) {
        accommodationService.deleteAccommodation(accommodationId);
        return "Accommodation deleted successfully with ID: " + accommodationId;
    }
}

