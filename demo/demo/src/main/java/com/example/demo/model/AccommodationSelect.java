package com.example.demo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.repository.cdi.Eager;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table
@Data
@NoArgsConstructor
@AllArgsConstructor

public class AccommodationSelect {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long accommodationSelectId;

    private LocalDateTime accommodationStartTime;
    private LocalDateTime accommodationEndTime;
    private Double totalAccommodationPrice;

    // ----- Getters and Setters -----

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

    public Double getTotalAccommodationPrice() {
        return totalAccommodationPrice;
    }

    public void setTotalAccommodationPrice(Double totalAccommodationPrice) {
        this.totalAccommodationPrice = totalAccommodationPrice;
    }

    @ManyToOne
    @JoinColumn(name = "phaseId")
    private Phase phase;

    @ManyToOne
    @JoinColumn(name = "accommodationId")
    private Accommodation accommodation;




}
