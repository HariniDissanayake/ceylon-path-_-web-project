package com.example.demo.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "accommodationselect")
public class AccommodationSelect {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long accommodationSelectId;

    private LocalDateTime accommodationStartTime;
    private LocalDateTime accommodationEndTime;

    @ManyToOne
    @JoinColumn(name = "phaseId")
    private Phase phase;

    @ManyToOne
    @JoinColumn(name = "accommodationId")
    private Accommodation accommodation;

    // --- Constructors ---

    public AccommodationSelect() {
    }

    public AccommodationSelect(LocalDateTime accommodationStartTime, LocalDateTime accommodationEndTime, Phase phase, Accommodation accommodation) {
        this.accommodationStartTime = accommodationStartTime;
        this.accommodationEndTime = accommodationEndTime;
        this.phase = phase;
        this.accommodation = accommodation;
    }



    public Long getAccommodationSelectId() {
        return accommodationSelectId;
    }

    public void setAccommodationSelectId(Long accommodationSelectId) {
        this.accommodationSelectId = accommodationSelectId;
    }

    public LocalDateTime getAccommodationStartTime() {
        return accommodationStartTime;
    }

    public void setAccommodationStartTime(LocalDateTime accommodationStartTime) {
        this.accommodationStartTime = accommodationStartTime;
    }

    public LocalDateTime getAccommodationEndTime() {
        return accommodationEndTime;
    }

    public void setAccommodationEndTime(LocalDateTime accommodationEndTime) {
        this.accommodationEndTime = accommodationEndTime;
    }

    public Phase getPhase() {
        return phase;
    }

    public void setPhase(Phase phase) {
        this.phase = phase;
    }

    public Accommodation getAccommodation() {
        return accommodation;
    }

    public void setAccommodation(Accommodation accommodation) {
        this.accommodation = accommodation;
    }
}