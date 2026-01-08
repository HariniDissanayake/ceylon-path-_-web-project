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


    public Place createPlace(Place place) {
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
        Place existingPlace = getPlaceById(placeId);

        existingPlace.setPlaceName(updatedPlace.getPlaceName());
        existingPlace.setPlaceDescription(updatedPlace.getPlaceDescription());
        existingPlace.setPlacePhoto(updatedPlace.getPlacePhoto());
        existingPlace.setPlaceLink(updatedPlace.getPlaceLink());
        existingPlace.setPlaceCost(updatedPlace.getPlaceCost());

        return placeRepo.save(existingPlace);
    }


    public void deletePlace(Long placeId) {
        placeRepo.deleteById(placeId);
    }
}

