package com.example.demo.controller;

import com.example.demo.model.TravelModeSelect;
import com.example.demo.service.TravelModeSelectService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/travelmodeselects")
public class TravelModeSelectController {
    private final TravelModeSelectService travelModeSelectService;

    public TravelModeSelectController(TravelModeSelectService travelModeSelectService) {
        this.travelModeSelectService = travelModeSelectService;
    }
    @PostMapping
    public TravelModeSelect createTravelModeSelect(@RequestBody TravelModeSelect travelModeSelect) {
        return travelModeSelectService.createTravelModeSelect(travelModeSelect);
    }
    @GetMapping
    public List<TravelModeSelect> getAllTravelModeSelects() {
        return travelModeSelectService.getAllTravelModeSelects();
    }
    @GetMapping("/{id}")
    public TravelModeSelect getTravelModeSelectById(@PathVariable Long id) {
        return travelModeSelectService.getTravelModeSelectById(id);
    }
    @PutMapping("/{id}")
    public TravelModeSelect updateTravelModeSelect(@PathVariable Long id, @RequestBody TravelModeSelect travelModeSelect) {
        return travelModeSelectService.updateTravelModeSelect(id, travelModeSelect);
    }
    @DeleteMapping("/{id}")
    public String deleteTravelModeSelect(@PathVariable Long id) {
        travelModeSelectService.deleteTravelModeSelect(id);
        return "TravelModeSelect deleted successfully with ID: " + id;
    }


}
