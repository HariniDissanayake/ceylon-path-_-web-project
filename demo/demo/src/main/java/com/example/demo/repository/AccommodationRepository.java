package com.example.demo.repository;

import com.example.demo.model.Accommodation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AccommodationRepository extends JpaRepository<Accommodation, Long> {

    // Existing method
    Accommodation findByAccommodationName(String accommodationName);

    // NEW: This will fetch only the Jaffna records by their ID range
    List<Accommodation> findByAccommodationIdBetween(Long start, Long end);
}



