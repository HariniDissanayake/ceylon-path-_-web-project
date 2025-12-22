package com.example.demo.repository;

import com.example.demo.model.Phase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PhaseRepository extends JpaRepository<Phase, Long> {
    List<Phase> findByTripTripId(Long tripId); // keep this for getting phases by trip
    List<Phase> findByAreaContainingIgnoreCase(String area); // corrected method
}

