package com.example.demo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Place {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long placeId;

    private String placeName;
    private String placeDescription;
    private String photo;
    private String link;
    private Double cost;

    @OneToMany(mappedBy = "place", cascade = CascadeType.ALL)
    private List<PlaceSelect> placeSelects = new ArrayList<>();
}
