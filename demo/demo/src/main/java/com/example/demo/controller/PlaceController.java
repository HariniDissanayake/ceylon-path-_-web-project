package com.example.demo.controller;

import com.example.demo.model.Place;
import com.example.demo.service.PlaceService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/places")

public class PlaceController {
    private final PlaceService placeService;

    public PlaceController(PlaceService placeService) {
        this.placeService = placeService;
    }

    @PostMapping
    public Place createPlace(@RequestBody Place place) {
        return placeService.createPlace(place);
    }
    @GetMapping
    public List<Place> getAllPlaces() {
        return placeService.getAllPlaces();
    }
    @GetMapping("/{placeId}")
    public Place getPlaceById(@PathVariable Long placeId) {
        return placeService.getPlaceById(placeId);
    }
    @GetMapping("/name/{placeName}")
    public Place getPlaceByName(@PathVariable String placeName) {
        return placeService.getPlaceByName(placeName);
    }
    @PutMapping("/{placeId}")
    public Place updatePlace(@PathVariable Long placeId, @RequestBody Place place) {
        return placeService.updatePlace(placeId, place);
    }
    @DeleteMapping("/{placeId}")
    public String deletePlace(@PathVariable Long placeId) {
        placeService.deletePlace(placeId);
        return "Place deleted successfully with ID: " + placeId;
    }

}
