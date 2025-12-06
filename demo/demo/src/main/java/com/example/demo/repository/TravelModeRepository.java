package com.example.demo.repository;

import com.example.demo.model.TravelMode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TravelModeRepository extends JpaRepository<TravelMode, Long> {
    TravelMode findByTravelModeName(String travelModeName);

}
