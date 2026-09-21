package com.example.raven_backendprogramming.services;

public interface CheckoutService {
    PurchaseResponse placeOrder(Purchase purchase);
}
