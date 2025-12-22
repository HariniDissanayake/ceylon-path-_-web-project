package com.example.demo.service;

import com.example.demo.model.Accommodation;
import com.example.demo.repository.AccommodationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccommodationService {

    private final AccommodationRepository accommodationRepo;

    public AccommodationService(AccommodationRepository accommodationRepo) {
        this.accommodationRepo = accommodationRepo;
    }

    public Accommodation createAccommodation(Accommodation accommodation) {
        return accommodationRepo.save(accommodation);
    }

    public List<Accommodation> getAllAccommodations() {
        return accommodationRepo.findAll();
    }

    public Accommodation getAccommodationById(Long accommodationId) {
        return accommodationRepo.findById(accommodationId).orElseThrow();
    }
    public Accommodation getAccommodationByName(String name) {
        return accommodationRepo.findByAccommodationName(name);
    }

    public Accommodation updateAccommodation(Long accommodationId, Accommodation updatedAccommodation) {
        Accommodation existing = getAccommodationById(accommodationId);
        existing.setAccommodationName(updatedAccommodation.getAccommodationName());
        existing.setAccommodationDescription(updatedAccommodation.getAccommodationDescription());
        existing.setAccommodationPhoto(updatedAccommodation.getAccommodationPhoto());
        existing.setAccommodationlink(updatedAccommodation.getAccommodationlink());
        existing.setAccommodationCost(updatedAccommodation.getAccommodationCost());
        return accommodationRepo.save(existing);
    }
    public void deleteAccommodation(Long accommodationId) {
        accommodationRepo.deleteById(accommodationId);
    }












}
