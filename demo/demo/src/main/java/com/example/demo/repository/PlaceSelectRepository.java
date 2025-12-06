package com.example.demo.repository;

import com.example.demo.model.PlaceSelect;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PlaceSelectRepository extends JpaRepository<PlaceSelect, Long> {
    PlaceSelect findByPlaceSelectName(String placeSelectName);

}
