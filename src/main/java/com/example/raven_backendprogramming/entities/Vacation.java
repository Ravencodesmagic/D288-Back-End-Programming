package com.example.raven_backendprogramming.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.sql.Date;
import java.util.Set;

@Entity
@Table(name="vacations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Vacation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="vacation_id")
    private Long id;

    private String vacation_title;

    private String description;

    @Column(name = "travel_fare_price")
    private BigDecimal travel_price;

    private String image_URL;

    private Date create_date;

    private Date last_update;

    @OneToMany(mappedBy="vacation")
    private Set<Excursion> excursions;
}
