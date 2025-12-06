package com.example.demo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;

@Entity
@Table
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TravelMode {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long travelModeId;

    private String travelModeName;
    private String travelModeDescription;
    private String travelModePhoto;
    private String travelModeLink;
    private String travelModeCost;

   // @OneToMany(mappedBy = "travelMode", cascade = CascadeType.ALL)
   // private List<TravelModeSelect> travelModeSelects = new ArrayList<>();


}
