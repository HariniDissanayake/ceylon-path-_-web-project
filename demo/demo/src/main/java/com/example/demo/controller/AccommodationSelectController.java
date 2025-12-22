package com.example.demo.controller;

import com.example.demo.model.AccommodationSelect;
import com.example.demo.service.AccommodationSelectService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/accommodation-selects")

public class AccommodationSelectController {

    private final AccommodationSelectService accommodationSelectService;

    public AccommodationSelectController(AccommodationSelectService accommodationSelectService) {
        this.accommodationSelectService = accommodationSelectService;
    }

    @PostMapping
    public AccommodationSelect createAccommodationSelect(@RequestBody AccommodationSelect accommodationSelect) {
        return accommodationSelectService.addAccommodationSelect(accommodationSelect);
    }
    @GetMapping
    public List<AccommodationSelect> getAllAccommodationSelects() {
        return accommodationSelectService.getAllAccommodationSelects();
    }

    @GetMapping("/{accommodationSelectId}")
    public Optional<AccommodationSelect> getAccommodationSelectById(@PathVariable Long accommodationSelectId) {
        return accommodationSelectService.getAccommodationSelectById(accommodationSelectId);
    }
    //@PutMapping("/{accommodationSelectId}")
    //public AccommodationSelect updateAccommodationSelect(@PathVariable Long accommodationSelectId, @RequestBody AccommodationSelect accommodationSelect) {
      //  return accommodationSelectService.updateAccommodationSelect(accommodationSelectId, accommodationSelect);
   // }
    @DeleteMapping("/{accommodationSelectId}")
    public String deleteAccommodationSelect(@PathVariable Long accommodationSelectId) {
        accommodationSelectService.deleteAccommodationSelect(accommodationSelectId);
        return "Accommodation selection deleted successfully with ID: " + accommodationSelectId;
    }





}
