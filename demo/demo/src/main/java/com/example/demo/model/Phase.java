package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "phase")
public class Phase {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "phase_id")
    private Long phaseId;

    private String area;

    @Column(name = "start_date")
    private LocalDate startdate;

    @Column(name = "end_date")
    private LocalDate enddate;

    @ManyToOne
    @JoinColumn(name = "trip_id") // Matches your DB column
    @JsonIgnore
    private Trip trip;
    @OneToMany(mappedBy = "phase", cascade = CascadeType.ALL)
    private List<AccommodationSelect> accommodationSelects;

    @OneToMany(mappedBy = "phase", cascade = CascadeType.ALL)
    private List<PlaceSelect> placeSelects;

    @OneToMany(mappedBy = "phase", cascade = CascadeType.ALL)
    private List<RestaurantSelect> restaurantSelects;




    public List<AccommodationSelect> getAccommodationSelects() {
        return accommodationSelects;
    }

    public void setAccommodationSelects(List<AccommodationSelect> accommodationSelects) {
        this.accommodationSelects = accommodationSelects;
    }

    public List<PlaceSelect> getPlaceSelects() {
        return placeSelects;
    }

    public void setPlaceSelects(List<PlaceSelect> placeSelects) {
        this.placeSelects = placeSelects;
    }

    public List<RestaurantSelect> getRestaurantSelects() {
        return restaurantSelects;
    }

    public void setRestaurantSelects(List<RestaurantSelect> restaurantSelects) {
        this.restaurantSelects = restaurantSelects;
    }



    public Phase() {}

    public Long getPhaseId() { return phaseId; }
    public void setPhaseId(Long phaseId) { this.phaseId = phaseId; }
    public String getArea() { return area; }
    public void setArea(String area) { this.area = area; }
    public LocalDate getStartdate() { return startdate; }
    public void setStartdate(LocalDate startdate) { this.startdate = startdate; }
    public LocalDate getEnddate() { return enddate; }
    public void setEnddate(LocalDate enddate) { this.enddate = enddate; }
    public Trip getTrip() { return trip; }
    public void setTrip(Trip trip) { this.trip = trip; }

    }

