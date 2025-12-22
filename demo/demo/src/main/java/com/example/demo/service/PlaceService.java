package com.example.demo.service;

import com.example.demo.model.Place;
import com.example.demo.repository.PlaceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlaceService {

    private final PlaceRepository placeRepo;

    public PlaceService(PlaceRepository placeRepo) {
        this.placeRepo = placeRepo;
    }

    // CREATE (manual ID)
    public Place createPlace(Place place) {
        return placeRepo.save(place);
    }

    // READ ALL
    public List<Place> getAllPlaces() {
        return placeRepo.findAll();
    }

    // READ BY ID
    public Place getPlaceById(Long placeId) {
        return placeRepo.findById(placeId)
                .orElseThrow(() -> new RuntimeException("Place not found"));
    }

    // READ BY NAME
    public Place getPlaceByName(String placeName) {
        return placeRepo.findByPlaceName(placeName);
    }

    // UPDATE
    public Place updatePlace(Long placeId, Place updatedPlace) {
        Place existingPlace = getPlaceById(placeId);

        existingPlace.setPlaceName(updatedPlace.getPlaceName());
        existingPlace.setPlaceDescription(updatedPlace.getPlaceDescription());
        existingPlace.setPlacePhoto(updatedPlace.getPlacePhoto());
        existingPlace.setPlaceLink(updatedPlace.getPlaceLink());
        existingPlace.setPlaceCost(updatedPlace.getPlaceCost());

        return placeRepo.save(existingPlace);
    }

    // DELETE
    public void deletePlace(Long placeId) {
        placeRepo.deleteById(placeId);
    }
}

