package com.example.raven_backendprogramming.services;

import com.example.raven_backendprogramming.entities.Cart;
import com.example.raven_backendprogramming.entities.CartItem;
import com.example.raven_backendprogramming.entities.Customer;
import lombok.Data;

import java.util.Set;

@Data
public class Purchase {

    private Customer customer;
    private Cart cart;
    private Set<CartItem> cartItems;
}
