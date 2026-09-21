package com.example.raven_backendprogramming.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;

import java.sql.Date;
import java.util.Set;

@Entity
@Table(name="customers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="customer_id")
    private Long id;

    @NotBlank
    private String firstName;

    @NotBlank
    private String lastName;

    @NotBlank
    private String address;

    @NotBlank
    private String postal_code;

    @NotBlank
    private String phone;

    private Date create_date;
    private Date last_update;

    @ManyToOne
    @JoinColumn(name="division_id")
    private Division division;

    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL)
    protected Set<Cart> carts;
    @jakarta.persistence.Id
    private Long customer_id;

    public void setCustomer_id(Long customer_id) {
        this.customer_id = customer_id;
    }

    public Long getCustomer_id() {
        return customer_id;
    }


}