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
public class TravelModeSelect {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long travelModeSelectId;
    private LocalDate cameTime;
    private LocalDate endTime;
    private Double totalSpendTime;
    private Double cost;

    // ----- Getters and Setters -----

    public Long getTravelModeSelectId() {
        return travelModeSelectId;
    }

    public void setTravelModeSelectId(Long travelModeSelectId) {
        this.travelModeSelectId = travelModeSelectId;
    }

    public LocalDate getCameTime() {
        return cameTime;
    }

    public void setCameTime(LocalDate cameTime) {
        this.cameTime = cameTime;
    }

    public LocalDate getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDate endTime) {
        this.endTime = endTime;
    }

    public Double getTotalSpendTime() {
        return totalSpendTime;
    }

    public void setTotalSpendTime(Double totalSpendTime) {
        this.totalSpendTime = totalSpendTime;
    }

    public Double getCost() {
        return cost;
    }

    public void setCost(Double cost) {
        this.cost = cost;
    }

    public Phase getPhase() {
        return phase;
    }

    public void setPhase(Phase phase) {
        this.phase = phase;
    }

    public TravelMode getTravelMode() {
        return travelMode;
    }

    public void setTravelMode(TravelMode travelMode) {
        this.travelMode = travelMode;
    }

    @ManyToOne
    @JoinColumn(name = "phaseId")
    private Phase phase;

    @ManyToOne
    @JoinColumn(name = "travelModeId")
    private TravelMode travelMode;





}
