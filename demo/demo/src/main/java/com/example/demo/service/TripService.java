package com.example.demo.service;

import com.example.demo.model.Trip;
import com.example.demo.model.User;
import com.example.demo.repository.TripRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TripService {
    private final TripRepository tripRepository;
    private final UserRepository userRepository;

    public TripService(TripRepository tripRepository, UserRepository userRepository) {
        this.tripRepository = tripRepository;
        this.userRepository = userRepository;
    }
    public Trip createTrip(Long userId, Trip trip) {
        // Find user by ID
        User user = userRepository.findById(userId).orElse(null);

        if (user == null) {
            throw new IllegalArgumentException("User not found");
        }

        // Associate the user with the trip
        trip.setUser(user);

        // Save and return the trip
        return tripRepository.save(trip);
    }

    public List<Trip> getAllTrips(){
        return tripRepository.findAll();
    }

    public Trip getTripById(Long tripId){
        return tripRepository.findById(tripId)
                .orElseThrow(() -> new IllegalArgumentException("Trip not found"));
    }

    public List<Trip> getTripsByUser(Long userId){
        return tripRepository.findByUserUserId(userId);
    }
    public Trip updateTrip(Long tripId, Trip updatedTrip){
        Trip trip = tripRepository.findById(tripId)
                .orElseThrow(() -> new IllegalArgumentException("Trip not found"));

        trip.setTripName(updatedTrip.getTripName());
        trip.setTripDescription(updatedTrip.getTripDescription());
        trip.setStartDate(updatedTrip.getStartDate());
        trip.setEndDate(updatedTrip.getEndDate());

        return tripRepository.save(trip);
    }
    public void deleteTrip(Long tripId){
        if(!tripRepository.existsById(tripId)){
            throw new IllegalArgumentException("Trip not found");
        }
        tripRepository.deleteById(tripId);
    }
    public List<Trip> getTripsByName(String name){
        return tripRepository.findByTripNameContainingIgnoreCase(name);
    }



}

