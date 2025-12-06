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

    @ManyToOne
    @JoinColumn(name = "phaseId")
    private Phase phase;

    @ManyToOne
    @JoinColumn(name = "placeId")
    private Place place;

}
