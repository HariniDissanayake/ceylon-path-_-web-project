package com.example.demo.controller;

import com.example.demo.model.Trip;
import com.example.demo.service.TripService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/trips")
public class TripController {

    private final TripService tripService;
    public TripController(TripService tripService) {
        this.tripService = tripService;
    }
    @PostMapping("/user/{userId}")
    public Trip createTrip(@PathVariable Long userId, @RequestBody Trip trip) {
        return tripService.createTrip(userId, trip);
    }

    @GetMapping("/user/{userId}")
    public List<Trip> getTripsByUser(@PathVariable Long userId) {
        return tripService.getTripsByUser(userId);
    }

    @GetMapping("/{tripId}")
    public Trip getTrip(@PathVariable Long tripId) {
        return tripService.getTripById(tripId);
    }

    @GetMapping
    public List<Trip> getAllTrips() {
        return tripService.getAllTrips();
    }

    @PutMapping("/{tripId}")
    public Trip updateTrip(@PathVariable Long tripId, @RequestBody Trip updatedTrip) {
        return tripService.updateTrip(tripId, updatedTrip);
    }

    @DeleteMapping("/{tripId}")
    public String deleteTrip(@PathVariable Long tripId) {
        tripService.deleteTrip(tripId);
        return "Trip deleted successfully with ID: " + tripId;
    }


}
