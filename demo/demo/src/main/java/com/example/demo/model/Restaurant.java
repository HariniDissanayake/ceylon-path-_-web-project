package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "restaurant")
public class Restaurant {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "restaurant_id")
    private Long restaurantId;

    @Column(name = "restaurant_name")
    private String restaurantName;

    @Column(name = "restaurant_description", columnDefinition = "TEXT")
    private String restaurantDescription;

    @Column(name = "restaurantphoto", columnDefinition = "TEXT")
    private String restaurantphoto;

    @Column(name = "restaurant_link", columnDefinition = "TEXT")
    private String restaurantLink;

    @Column(name = "restaurant_cost")
    private String restaurantCost;
// Inside com.example.demo.model.Restaurant

    @ManyToOne // Assuming a restaurant belongs to a phase
    @JoinColumn(name = "phase_id") // Creates the foreign key column
    private Phase phase;

    // Add these to your class
    public Phase getPhase() {
        return phase;
    }

    public void setPhase(Phase phase) {
        this.phase = phase;
    }

    public Restaurant() {
    }


    public Restaurant(Long restaurantId, String restaurantName, String restaurantDescription,
                      String restaurantphoto, String restaurantLink, String restaurantCost) {
        this.restaurantId = restaurantId;
        this.restaurantName = restaurantName;
        this.restaurantDescription = restaurantDescription;
        this.restaurantphoto = restaurantphoto;
        this.restaurantLink = restaurantLink;
        this.restaurantCost = restaurantCost;
    }



    public Long getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(Long restaurantId) {
        this.restaurantId = restaurantId;
    }

    public String getRestaurantName() {
        return restaurantName;
    }

    public void setRestaurantName(String restaurantName) {
        this.restaurantName = restaurantName;
    }

    public String getRestaurantDescription() {
        return restaurantDescription;
    }

    public void setRestaurantDescription(String restaurantDescription) {
        this.restaurantDescription = restaurantDescription;
    }

    public String getRestaurantphoto() {
        return restaurantphoto;
    }

    public void setRestaurantphoto(String restaurantphoto) {
        this.restaurantphoto = restaurantphoto;
    }

    public String getRestaurantLink() {
        return restaurantLink;
    }

    public void setRestaurantLink(String restaurantLink) {
        this.restaurantLink = restaurantLink;
    }

    public String getRestaurantCost() {
        return restaurantCost;
    }

    public void setRestaurantCost(String restaurantCost) {
        this.restaurantCost = restaurantCost;
    }
}