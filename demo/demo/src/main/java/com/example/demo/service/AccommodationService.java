package com.example.demo.service;

import com.example.demo.model.Accommodation;
import com.example.demo.model.Phase;
import com.example.demo.repository.AccommodationRepository;
import com.example.demo.repository.PhaseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccommodationService {

    private final AccommodationRepository accommodationRepo;
    private final PhaseRepository phaseRepo;

    // Only ONE constructor is needed
    public AccommodationService(AccommodationRepository accommodationRepo, PhaseRepository phaseRepo) {
        this.accommodationRepo = accommodationRepo;
        this.phaseRepo = phaseRepo;
    }

    // Only ONE create method is needed
    public Accommodation createAccommodation(Accommodation accommodation) {
        // Link the Phase entity correctly before saving
        if (accommodation.getPhase() != null && accommodation.getPhase().getPhaseId() != null) {
            Phase phase = phaseRepo.findById(accommodation.getPhase().getPhaseId())
                    .orElseThrow(() -> new RuntimeException("Phase not found with ID: " + accommodation.getPhase().getPhaseId()));
            accommodation.setPhase(phase);
        }
        return accommodationRepo.save(accommodation);
    }

    public List<Accommodation> getAllAccommodations() {
        return accommodationRepo.findAll();
    }

    public Accommodation getAccommodationById(Long accommodationId) {
        return accommodationRepo.findById(accommodationId)
                .orElseThrow(() -> new RuntimeException("Accommodation not found"));
    }

    public Accommodation getAccommodationByName(String name) {
        return accommodationRepo.findByAccommodationName(name);
    }


    public Accommodation updateAccommodation(Long accommodationId, Accommodation updatedAccommodation) {
        Accommodation existing = getAccommodationById(accommodationId);

        // Update basic fields
        existing.setAccommodationName(updatedAccommodation.getAccommodationName());
        existing.setAccommodationDescription(updatedAccommodation.getAccommodationDescription());
        existing.setAccommodationlink(updatedAccommodation.getAccommodationlink());
        existing.setAccommodationCost(updatedAccommodation.getAccommodationCost());

        // Update Phase relationship
        if (updatedAccommodation.getPhase() != null && updatedAccommodation.getPhase().getPhaseId() != null) {
            Phase phase = phaseRepo.findById(updatedAccommodation.getPhase().getPhaseId())
                    .orElseThrow(() -> new RuntimeException("Phase not found"));
            existing.setPhase(phase);
        } else {
            existing.setPhase(null);
        }

        return accommodationRepo.save(existing);
    }

    public void deleteAccommodation(Long accommodationId) {
        accommodationRepo.deleteById(accommodationId);
    }

    public long getAccommodationsCount() {
        return accommodationRepo.count();
    }
}