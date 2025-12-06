package com.example.demo.controller;

import com.example.demo.model.PlaceSelect;
import com.example.demo.service.PlaceSelectService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/placeselects")
public class PlaceSelectController {

    private final PlaceSelectService placeSelectService;

    public PlaceSelectController(PlaceSelectService placeSelectService) {
        this.placeSelectService = placeSelectService;
    }

    @PostMapping
    public PlaceSelect createPlaceSelect(@RequestBody PlaceSelect placeSelect) {
        return placeSelectService.createPlaceSelect(placeSelect);
    }
    @GetMapping
    public List<PlaceSelect> getAllPlaceSelects() {
        return placeSelectService.getAllPlaceSelects();
    }
    @GetMapping("/{placeSelectId}")
    public PlaceSelect getPlaceSelectById(@PathVariable Long placeSelectId) {
        return placeSelectService.getPlaceSelectById(placeSelectId);
    }
    @GetMapping("/name/{placeSelectName}")
    public PlaceSelect getPlaceSelectByName(@PathVariable String placeSelectName) {
        return placeSelectService.getPlaceSelectByName(placeSelectName);
    }
    @PutMapping("/{placeSelectId}")
    public PlaceSelect updatePlaceSelect(@PathVariable Long placeSelectId, @RequestBody PlaceSelect placeSelect) {
        return placeSelectService.updatePlaceSelect(placeSelectId, placeSelect);
    }
    @DeleteMapping("/{placeSelectId}")
    public String deletePlaceSelect(@PathVariable Long placeSelectId) {
        placeSelectService.deletePlaceSelect(placeSelectId);
        return "Place selection deleted successfully with ID: " + placeSelectId;
    }







}
