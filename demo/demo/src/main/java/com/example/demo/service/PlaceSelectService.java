package com.example.demo.service;

import com.example.demo.model.PlaceSelect;
import com.example.demo.repository.PlaceSelectRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlaceSelectService {
    private final PlaceSelectRepository placeSelectRepo;

    public PlaceSelectService(PlaceSelectRepository placeSelectRepo) {
        this.placeSelectRepo = placeSelectRepo;
    }

    public PlaceSelect createPlaceSelect(PlaceSelect placeSelect) {
        return placeSelectRepo.save(placeSelect);
    }

    public List<PlaceSelect> getAllPlaceSelects() {
        return placeSelectRepo.findAll();
    }
    public PlaceSelect getPlaceSelectById(Long placeSelectId) {
        return placeSelectRepo.findById(placeSelectId).orElseThrow();
    }


    public PlaceSelect updatePlaceSelect(Long placeSelectId, PlaceSelect updatedPlaceSelect) {
        PlaceSelect existing = getPlaceSelectById(placeSelectId);
        existing.setStartDate(updatedPlaceSelect.getStartDate());
        existing.setEndDate(updatedPlaceSelect.getEndDate());

        return placeSelectRepo.save(existing);
    }

    public void deletePlaceSelect(Long placeSelectId) {
        placeSelectRepo.deleteById(placeSelectId);
    }


}
