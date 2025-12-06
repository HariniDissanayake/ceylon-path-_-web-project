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

    @ManyToOne
    @JoinColumn(name = "phaseId")
    private Phase phase;

    @ManyToOne
    @JoinColumn(name = "accommodationId")
    private Accommodation accommodation;




}
