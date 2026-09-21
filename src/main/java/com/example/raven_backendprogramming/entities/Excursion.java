package com.example.raven_backendprogramming.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;

import java.math.BigDecimal;
import java.sql.Date;
import java.util.Set;

@Entity
@Table(name="excursions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Excursion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="excursion_id")
    private Long id;

    private String excursion_title;
    private BigDecimal excursion_price;
    private String image_URL;

    private Date create_date;
    private Date last_update;

    @ManyToOne
    @JoinColumn(name="vacation_id")
    private Vacation vacation;

    @ManyToMany(mappedBy="excursions")
    private Set<CartItem> cartItems;
    @jakarta.persistence.Id
    private Long excursion_id;

    public void setExcursion_id(Long excursion_id) {
        this.excursion_id = excursion_id;
    }

    public Long getExcursion_id() {
        return excursion_id;
    }
}
