package com.example.demo.service;

import com.example.demo.model.TravelMode;
import com.example.demo.repository.TravelModeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TravelModeService {

    private final TravelModeRepository travelModeRepo;

    public TravelModeService(TravelModeRepository travelModeRepo) {
        this.travelModeRepo = travelModeRepo;
    }

    public TravelMode createTravelMode(TravelMode travelMode) {
        return travelModeRepo.save(travelMode);
    }

    public List<TravelMode> getAllTravelModes() {
        return travelModeRepo.findAll();
    }

    public TravelMode getTravelModeById(Long travelModeId) {
        return travelModeRepo.findById(travelModeId).orElseThrow();
    }

    public TravelMode getTravelModeByName(String travelModeName) {
        return travelModeRepo.findByTravelModeName(travelModeName);
    }

    public TravelMode updateTravelMode(Long travelModeId, TravelMode updatedMode) {
        TravelMode existing = getTravelModeById(travelModeId);
        existing.setTravelModeName(updatedMode.getTravelModeName());
        existing.setTravelModeDescription(updatedMode.getTravelModeDescription());
        existing.setTravelModePhoto(updatedMode.getTravelModePhoto());
        existing.setTravelModeLink(updatedMode.getTravelModeLink());
        existing.setTravelModeCost(updatedMode.getTravelModeCost());
        return travelModeRepo.save(existing);
    }

    public void deleteTravelMode(Long travelModeId) {
        travelModeRepo.deleteById(travelModeId);
    }


}
