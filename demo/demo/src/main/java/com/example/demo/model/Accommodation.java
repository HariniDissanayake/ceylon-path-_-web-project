package com.example.demo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Accommodation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long accommodationId;

    private String accommodationName;
    private String accommodationDescription;
    private String accommodationPhoto;
    private String accommodationlink;
    private String accommodationCost;

    @OneToMany(mappedBy = "accommodation", cascade = CascadeType.ALL)
   private List<AccommodationSelect> accommodationSelects = new ArrayList<>();


}
