package com.example.demo.service;

import com.example.demo.model.Phase;
import com.example.demo.model.Trip;
import com.example.demo.repository.PhaseRepository;
import com.example.demo.repository.TripRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PhaseService {

    private final PhaseRepository phaseRepo;
    private final TripRepository tripRepo;

    public PhaseService(PhaseRepository phaseRepo, TripRepository tripRepo){
        this.phaseRepo = phaseRepo;
        this.tripRepo = tripRepo;
    }

    public Phase createPhase(Long tripId, Phase phase){
        Trip trip = tripRepo.findById(tripId)
                .orElseThrow(() -> new IllegalArgumentException("Trip not found"));
        phase.setTrip(trip);
        return phaseRepo.save(phase);
    }

    public  List<Phase> getAllPhases(){
        return phaseRepo.findAll();
    }

    public Phase getPhaseById(Long phaseId){
        return phaseRepo.findById(phaseId)
                .orElseThrow(() -> new IllegalArgumentException("Phase not found"));
    }

    public List<Phase> getPhasesByTrip(Long tripId){
        return phaseRepo.findByTripTripId(tripId);
    }

    public Phase updatePhase(Long phaseId, Phase updatedPhase){
        Phase phase = phaseRepo.findById(phaseId)
                .orElseThrow(() -> new IllegalArgumentException("Phase not found"));


        phase.setArea(updatedPhase.getArea());
        phase.setStartdate(updatedPhase.getStartdate());
        phase.setEnddate(updatedPhase.getEnddate());

        return phaseRepo.save(phase);
    }

    public void deletePhase(Long phaseId){
        if(!phaseRepo.existsById(phaseId)){
            throw new IllegalArgumentException("Phase not found");
        }
        phaseRepo.deleteById(phaseId);
    }
    public List<Phase> getPhasesByArea(String area){
        return phaseRepo.findByAreaContainingIgnoreCase(area);
    }


}
