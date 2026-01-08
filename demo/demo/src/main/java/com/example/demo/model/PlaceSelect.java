package com.example.demo.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "placeselect")
public class PlaceSelect {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long placeSelectId;

    private LocalDate startDate;
    private LocalDate endDate;

    @ManyToOne
    @JoinColumn(name = "phaseId")
    private Phase phase;

    @ManyToOne
    @JoinColumn(name = "placeId")
    private Place place;


    public PlaceSelect() {
    }

    public PlaceSelect(LocalDate startDate, LocalDate endDate, Phase phase, Place place) {
        this.startDate = startDate;
        this.endDate = endDate;
        this.phase = phase;
        this.place = place;
    }


    public Long getPlaceSelectId() {
        return placeSelectId;
    }

    public void setPlaceSelectId(Long placeSelectId) {
        this.placeSelectId = placeSelectId;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    // These two methods fix the "cannot find symbol" error in your Controller
    public Phase getPhase() {
        return phase;
    }

    public void setPhase(Phase phase) {
        this.phase = phase;
    }

    public Place getPlace() {
        return place;
    }

    public void setPlace(Place place) {
        this.place = place;
    }
}
