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

    // ----- Getters and Setters -----

    public Long getTravelModeId() {
        return travelModeId;
    }

    public void setTravelModeId(Long travelModeId) {
        this.travelModeId = travelModeId;
    }

    public String getTravelModeName() {
        return travelModeName;
    }

    public void setTravelModeName(String travelModeName) {
        this.travelModeName = travelModeName;
    }

    public String getTravelModeDescription() {
        return travelModeDescription;
    }

    public void setTravelModeDescription(String travelModeDescription) {
        this.travelModeDescription = travelModeDescription;
    }

    public String getTravelModePhoto() {
        return travelModePhoto;
    }

    public void setTravelModePhoto(String travelModePhoto) {
        this.travelModePhoto = travelModePhoto;
    }

    public String getTravelModeLink() {
        return travelModeLink;
    }

    public void setTravelModeLink(String travelModeLink) {
        this.travelModeLink = travelModeLink;
    }

    public String getTravelModeCost() {
        return travelModeCost;
    }

    public void setTravelModeCost(String travelModeCost) {
        this.travelModeCost = travelModeCost;
    }

   // @OneToMany(mappedBy = "travelMode", cascade = CascadeType.ALL)
   // private List<TravelModeSelect> travelModeSelects = new ArrayList<>();


}
