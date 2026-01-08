package com.example.demo.repository;

import com.example.demo.model.Accommodation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AccommodationRepository extends JpaRepository<Accommodation, Long> {


    Accommodation findByAccommodationName(String accommodationName);


    List<Accommodation> findByAccommodationIdBetween(Long start, Long end);
}



