package com.example.demo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Phase {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long phaseId;
    private String area;
    private LocalDate startdate;
    private LocalDate enddate;

    @ManyToOne
    @JoinColumn(name = "tripId")
    private Trip trip;

    @OneToMany(mappedBy = "phase", cascade = CascadeType.ALL)
    private List<PlaceSelect> placeSelects = new ArrayList<>();

    @OneToMany(mappedBy = "phase", cascade = CascadeType.ALL)
    private List<AccommodationSelect> accommodationSelects = new ArrayList<>();

   // @OneToMany(mappedBy = "phase", cascade = CascadeType.ALL)
    //private List<TravelModeSelect> travelModeSelects = new ArrayList<>();

    //@OneToMany(mappedBy = "phase", cascade = CascadeType.ALL)
   // private List<RestaurantSelect> restaurantSelects = new ArrayList<>();

}
