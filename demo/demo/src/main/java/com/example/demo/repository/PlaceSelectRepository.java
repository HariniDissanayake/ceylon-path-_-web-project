package com.example.demo.repository;

import com.example.demo.model.PlaceSelect;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PlaceSelectRepository extends JpaRepository<PlaceSelect, Long> {


    List<PlaceSelect> findByPlace_PlaceName(String placeName);

}
