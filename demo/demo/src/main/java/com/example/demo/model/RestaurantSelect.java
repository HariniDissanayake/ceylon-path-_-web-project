package com.example.demo.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "restaurantselect")
public class RestaurantSelect {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long restaurantSelectId;

   ;

    private LocalDateTime cameTime; // Change from LocalDate to LocalDateTime
    private LocalDateTime endTime;  // Change from LocalDate to LocalDateTime

    @ManyToOne
    @JoinColumn(name = "phaseId")
    private Phase phase;

    @ManyToOne
    @JoinColumn(name = "restaurantId")
    private Restaurant restaurant;

    public RestaurantSelect() {}

    public RestaurantSelect(LocalDateTime cameTime, LocalDateTime endTime, Phase phase, Restaurant restaurant) {
        this.cameTime = cameTime;
        this.endTime = endTime;
        this.phase = phase;
        this.restaurant = restaurant;
    }


    public Long getRestaurantSelectId() {
        return restaurantSelectId;
    }

    public void setRestaurantSelectId(Long restaurantSelectId) {
        this.restaurantSelectId = restaurantSelectId;
    }

    public LocalDateTime getCameTime() {
        return cameTime;
    }

    public void setCameTime(LocalDateTime cameTime) {
        this.cameTime = cameTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public Phase getPhase() {
        return phase;
    }

    public void setPhase(Phase phase) {
        this.phase = phase;
    }

    public Restaurant getRestaurant() {
        return restaurant;
    }

    public void setRestaurant(Restaurant restaurant) {
        this.restaurant = restaurant;
    }
}