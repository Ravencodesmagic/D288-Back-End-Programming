package com.example.raven_backendprogramming.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;

import java.sql.Date;
import java.util.Set;

@Entity
@Table(name="countries")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Country {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="country_id")
    private Long id;

    @Column(name="country_name")
    private String country_name;

    @Column(name="create_date")
    private Date create_date;

    @Column(name="last_update")
    private Date last_update;

    @OneToMany(mappedBy = "country")
    private Set<Division> divisions;
    @jakarta.persistence.Id
    private Long country_id;

    public void setCountry_id(Long country_id) {
        this.country_id = country_id;
    }

    public Long getCountry_id() {
        return country_id;
    }
}
