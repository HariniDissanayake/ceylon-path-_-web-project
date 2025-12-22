package com.example.demo.service;

import com.example.demo.model.AccommodationSelect;
import com.example.demo.repository.AccommodationSelectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AccommodationSelectService {

    @Autowired
    private AccommodationSelectRepository accommodationSelectRepository;

    public AccommodationSelect addAccommodationSelect(AccommodationSelect accommodationSelect) {
        return accommodationSelectRepository.save(accommodationSelect);
    }

    public List<AccommodationSelect> getAllAccommodationSelects() {
        return accommodationSelectRepository.findAll();
    }

    public Optional<AccommodationSelect> getAccommodationSelectById(Long id) {
        return accommodationSelectRepository.findById(id);
    }

    //public AccommodationSelect updateAccommodationSelect(Long id, AccommodationSelect updatedSelect) {
        //return accommodationSelectRepository.findById(id).map(existing -> {
          //  existing.setAccommodationStartTime(updatedSelect.getAccommodationStartTime());
           // existing.setAccommodationEndTime(updatedSelect.getAccommodationEndTime());
           // existing.setTotalAccommodationPrice(updatedSelect.getTotalAccommodationPrice());
           // return accommodationSelectRepository.save(existing);
       // }).orElseThrow(() -> new RuntimeException("Accommodation selection not found"));
   // }

    public void deleteAccommodationSelect(Long id) {
       accommodationSelectRepository.deleteById(id);
    }



}
