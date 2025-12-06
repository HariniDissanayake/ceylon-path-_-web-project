package com.example.demo.controller;

import com.example.demo.model.TravelMode;
import com.example.demo.service.TravelModeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/travelmodes")
public class TravelModeController {

    private final TravelModeService travelModeService;

    public TravelModeController(TravelModeService travelModeService) {
        this.travelModeService = travelModeService;
    }

    @PostMapping
    public TravelMode createTravelMode(@RequestBody TravelMode travelMode) {
        return travelModeService.createTravelMode(travelMode);
    }

    @GetMapping
    public List<TravelMode> getAllTravelModes() {
        return travelModeService.getAllTravelModes();
    }

    @GetMapping("/{travelModeId}")
    public TravelMode getTravelModeById(@PathVariable Long travelModeId) {
        return travelModeService.getTravelModeById(travelModeId);
    }

    @GetMapping("/name/{travelModeName}")
    public TravelMode getTravelModeByName(@PathVariable String travelModeName) {
        return travelModeService.getTravelModeByName(travelModeName);
    }

    @PutMapping("/{travelModeId}")
    public TravelMode updateTravelMode(@PathVariable Long travelModeId, @RequestBody TravelMode travelMode) {
        return travelModeService.updateTravelMode(travelModeId, travelMode);
    }

    @DeleteMapping("/{travelModeId}")
    public String deleteTravelMode(@PathVariable Long travelModeId) {
        travelModeService.deleteTravelMode(travelModeId);
        return "Travel mode deleted successfully with ID: " + travelModeId;
    }



}
