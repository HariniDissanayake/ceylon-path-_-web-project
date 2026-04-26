package com.example.demo.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "accommodation")
public class Accommodation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "accommodationId")
    private Long accommodationId;

    @Column(name = "accommodationName")
    private String accommodationName;

    @Column(name = "accommodationDescription", columnDefinition = "TEXT")
    private String accommodationDescription;

    @Column(name = "accommodationPhoto", columnDefinition = "TEXT")
    private String accommodationPhoto;

    @Column(name = "accommodationlink")
    private String accommodationlink;

    @Column(name = "accommodationCost")
    private String accommodationCost;

    @OneToMany(mappedBy = "accommodation", cascade = CascadeType.ALL)
    private List<AccommodationSelect> accommodationSelects = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "place_id")
    private Place place;

    @ManyToOne
    @JoinColumn(name = "phase_id")
    private Phase phase;

    // --- Constructors ---
    public Accommodation() {}

    public Accommodation(Long accommodationId, String accommodationName, String accommodationDescription,
                         String accommodationPhoto, String accommodationlink, String accommodationCost, Place place) {
        this.accommodationId = accommodationId;
        this.accommodationName = accommodationName;
        this.accommodationDescription = accommodationDescription;
        this.accommodationPhoto = accommodationPhoto;
        this.accommodationlink = accommodationlink;
        this.accommodationCost = accommodationCost;
        this.place = place;
    }

    // --- Getters and Setters ---
    public Long getAccommodationId() { return accommodationId; }
    public void setAccommodationId(Long accommodationId) { this.accommodationId = accommodationId; }

    public String getAccommodationName() { return accommodationName; }
    public void setAccommodationName(String accommodationName) { this.accommodationName = accommodationName; }

    public String getAccommodationDescription() { return accommodationDescription; }
    public void setAccommodationDescription(String accommodationDescription) { this.accommodationDescription = accommodationDescription; }

    public String getAccommodationPhoto() { return accommodationPhoto; }
    public void setAccommodationPhoto(String accommodationPhoto) { this.accommodationPhoto = accommodationPhoto; }

    public String getAccommodationlink() { return accommodationlink; }
    public void setAccommodationlink(String accommodationlink) { this.accommodationlink = accommodationlink; }

    public String getAccommodationCost() { return accommodationCost; }
    public void setAccommodationCost(String accommodationCost) { this.accommodationCost = accommodationCost; }

    public Place getPlace() { return place; }
    public void setPlace(Place place) { this.place = place; }

    public Phase getPhase() { return phase; }
    public void setPhase(Phase phase) { this.phase = phase; }

    public List<AccommodationSelect> getAccommodationSelects() { return accommodationSelects; }
    public void setAccommodationSelects(List<AccommodationSelect> accommodationSelects) { this.accommodationSelects = accommodationSelects; }
}