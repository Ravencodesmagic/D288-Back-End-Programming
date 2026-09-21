package com.example.raven_backendprogramming.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;

import java.math.BigDecimal;
import java.sql.Date;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name="carts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Cart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="cart_id")
    private Long id;

    private String orderTrackingNumber;
    private BigDecimal package_price;
    private Integer party_size;

    @Enumerated(EnumType.STRING)
    private StatusType status;

    private Date create_date;
    private Date last_update;

    @ManyToOne
    @JoinColumn(name="customer_id")
    private Customer customer;

    @OneToMany(mappedBy="cart", cascade=CascadeType.ALL)
    private Set<CartItem> cartItems;
    @jakarta.persistence.Id
    private Long cart_id;

    public void add(CartItem item){
        if(cartItems == null){
            cartItems = new HashSet<>();
        }
        cartItems.add(item);
        item.setCart(this);
    }

    public void setCart_id(Long cart_id) {
        this.cart_id = cart_id;
    }

    public Long getCart_id() {
        return cart_id;
    }
}
