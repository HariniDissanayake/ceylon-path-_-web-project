package com.example.demo.model;

import jakarta.persistence.*;
import java.time.LocalDate;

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
    private Trip trip;

    // Constructors
    public Phase() {}

    // Getters and Setters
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