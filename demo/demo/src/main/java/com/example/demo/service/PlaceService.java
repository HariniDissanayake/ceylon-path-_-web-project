package com.example.demo.service;

import com.example.demo.model.Phase;
import com.example.demo.model.Place;
import com.example.demo.repository.PhaseRepository; // Make sure this import is here
import com.example.demo.repository.PlaceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlaceService {

    private final PlaceRepository placeRepo;
    private final PhaseRepository phaseRepo; // 1. Declare this field

    // 2. Add phaseRepo to the constructor
    public PlaceService(PlaceRepository placeRepo, PhaseRepository phaseRepo) {
        this.placeRepo = placeRepo;
        this.phaseRepo = phaseRepo;
    }

    public Place createPlace(Place place) {
        // Optional: Add Phase lookup here if you want to support saving new places with Phases
        if (place.getPhase() != null && place.getPhase().getPhaseId() != null) {
            Phase phase = phaseRepo.findById(place.getPhase().getPhaseId())
                    .orElseThrow(() -> new RuntimeException("Phase not found"));
            place.setPhase(phase);
        }
        return placeRepo.save(place);
    }

    public List<Place> getAllPlaces() {
        return placeRepo.findAll();
    }

    public Place getPlaceById(Long placeId) {
        return placeRepo.findById(placeId)
                .orElseThrow(() -> new RuntimeException("Place not found"));
    }

    public Place getPlaceByName(String placeName) {
        return placeRepo.findByPlaceName(placeName);
    }

    public Place updatePlace(Long placeId, Place updatedPlace) {
        Place existing = getPlaceById(placeId);

        existing.setPlaceName(updatedPlace.getPlaceName());
        existing.setPlaceDescription(updatedPlace.getPlaceDescription());
        existing.setPlacePhoto(updatedPlace.getPlacePhoto());
        existing.setPlaceLink(updatedPlace.getPlaceLink());
        existing.setPlaceCost(updatedPlace.getPlaceCost());

        // Update Phase relationship
        if (updatedPlace.getPhase() != null && updatedPlace.getPhase().getPhaseId() != null) {
            Phase phase = phaseRepo.findById(updatedPlace.getPhase().getPhaseId())
                    .orElseThrow(() -> new RuntimeException("Phase not found"));
            existing.setPhase(phase);
        } else {
            existing.setPhase(null);
        }

        return placeRepo.save(existing);
    }

    public long getPlacesCount() {
        return placeRepo.count();
    }

    public void deletePlace(Long placeId) {
        placeRepo.deleteById(placeId);
    }
}