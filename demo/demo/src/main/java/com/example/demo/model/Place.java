package com.example.demo.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "place")
public class Place {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "place_id")
    private Long placeId;

    @Column(name = "placeName")
    private String placeName;

    @Column(name = "placeDescription", columnDefinition = "TEXT")
    private String placeDescription;

    @Column(name = "placePhoto", columnDefinition = "TEXT")
    private String placePhoto;

    @Column(name = "placeLink", columnDefinition = "TEXT")
    private String placeLink;

    @Column(name = "placeCost")
    private Double placeCost;

    @OneToMany(mappedBy = "place", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PlaceSelect> placeSelects = new ArrayList<>();

    // Added Phase Relationship
    @ManyToOne
    @JoinColumn(name = "phase_id")
    private Phase phase;

    public Place() {}

    // --- Getters and Setters ---
    public Long getPlaceId() { return placeId; }
    public void setPlaceId(Long placeId) { this.placeId = placeId; }

    public String getPlaceName() { return placeName; }
    public void setPlaceName(String placeName) { this.placeName = placeName; }

    public String getPlaceDescription() { return placeDescription; }
    public void setPlaceDescription(String placeDescription) { this.placeDescription = placeDescription; }

    public String getPlacePhoto() { return placePhoto; }
    public void setPlacePhoto(String placePhoto) { this.placePhoto = placePhoto; }

    public String getPlaceLink() { return placeLink; }
    public void setPlaceLink(String placeLink) { this.placeLink = placeLink; }

    public Double getPlaceCost() { return placeCost; }
    public void setPlaceCost(Double placeCost) { this.placeCost = placeCost; }

    public List<PlaceSelect> getPlaceSelects() { return placeSelects; }
    public void setPlaceSelects(List<PlaceSelect> placeSelects) { this.placeSelects = placeSelects; }

    // New Getters/Setters for Phase
    public Phase getPhase() { return phase; }
    public void setPhase(Phase phase) { this.phase = phase; }

    // --- Helper Methods ---
    public void addPlaceSelect(PlaceSelect select) {
        placeSelects.add(select);
        select.setPlace(this);
    }

    public void removePlaceSelect(PlaceSelect select) {
        placeSelects.remove(select);
        select.setPlace(null);
    }
}