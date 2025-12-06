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
public class Restaurant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long restaurantId;

    private String restaurantName;
    private String restaurantDescription;
    private String restaurantphoto;
    private String restaurantLink;
    private String restaurantCost;

   // @OneToMany(mappedBy = "restaurant", cascade = CascadeType.ALL)
    //private List<RestaurantSelect> restaurantSelects = new ArrayList<>();

}
