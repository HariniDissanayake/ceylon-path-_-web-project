package com.example.demo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlaceSelect {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long placeSelectId;
    private String placeSelectName;
    private String placeSelectDescription;
    private LocalDate startDate;
    private LocalDate endDate;
    private Double cost;


    // ----- Getters and Setters -----

    public Long getPlaceSelectId() {
        return placeSelectId;
    }

    public void setPlaceSelectId(Long placeSelectId) {
        this.placeSelectId = placeSelectId;
    }

    public String getPlaceSelectName() {
        return placeSelectName;
    }

    public void setPlaceSelectName(String placeSelectName) {
        this.placeSelectName = placeSelectName;
    }

    public String getPlaceSelectDescription() {
        return placeSelectDescription;
    }

    public void setPlaceSelectDescription(String placeSelectDescription) {
        this.placeSelectDescription = placeSelectDescription;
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

    public Double getCost() {
        return cost;
    }

    public void setCost(Double cost) {
        this.cost = cost;
    }


    @ManyToOne
    @JoinColumn(name = "phaseId")
    private Phase phase;

    @ManyToOne
    @JoinColumn(name = "placeId")
    private Place place;

}
