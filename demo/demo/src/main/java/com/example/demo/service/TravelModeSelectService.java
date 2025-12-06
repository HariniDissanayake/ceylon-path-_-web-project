package com.example.demo.service;

import com.example.demo.model.TravelModeSelect;
import com.example.demo.repository.TravelModelSelectRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TravelModeSelectService {
    private final TravelModelSelectRepository travelModeSelectRepo;

    public TravelModeSelectService(TravelModelSelectRepository travelModeSelectRepo) {
        this.travelModeSelectRepo = travelModeSelectRepo;
    }
    public TravelModeSelect createTravelModeSelect(TravelModeSelect travelModeSelect) {
        return travelModeSelectRepo.save(travelModeSelect);
    }
    public List<TravelModeSelect> getAllTravelModeSelects() {
        return travelModeSelectRepo.findAll();
    }
    public TravelModeSelect getTravelModeSelectById(Long id) {
        return travelModeSelectRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("TravelModeSelect not found with ID: " + id));
    }
    public TravelModeSelect updateTravelModeSelect(Long id, TravelModeSelect updatedSelect) {
        TravelModeSelect existing = getTravelModeSelectById(id);
        existing.setCameTime(updatedSelect.getCameTime());
        existing.setEndTime(updatedSelect.getEndTime());
        existing.setTotalSpendTime(updatedSelect.getTotalSpendTime());
        existing.setCost(updatedSelect.getCost());
        existing.setPhase(updatedSelect.getPhase());
        existing.setTravelMode(updatedSelect.getTravelMode());
        return travelModeSelectRepo.save(existing);
    }
    public void deleteTravelModeSelect(Long id) {
        travelModeSelectRepo.deleteById(id);
    }



}
