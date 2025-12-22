package com.example.demo.repository;

import com.example.demo.model.Place;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PlaceRepository extends JpaRepository<Place, Long> {
    Place findByPlaceName(String placeName);

    // Method to fetch Jaffna-specific IDs
    List<Place> findByPlaceIdBetween(Long start, Long end);
}