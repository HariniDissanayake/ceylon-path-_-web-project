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

    @ManyToOne
    @JoinColumn(name = "phaseId")
    private Phase phase;

    @ManyToOne
    @JoinColumn(name = "travelModeId")
    private TravelMode travelMode;





}
