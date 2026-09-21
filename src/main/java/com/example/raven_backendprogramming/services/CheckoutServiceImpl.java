package com.example.raven_backendprogramming.services;

import com.example.raven_backendprogramming.dao.CartRepository;
import com.example.raven_backendprogramming.entities.Cart;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class CheckoutServiceImpl implements CheckoutService {

    private CartRepository cartRepository;

    @Autowired
    public CheckoutServiceImpl(CartRepository cartRepository) {
        this.cartRepository = cartRepository;
    }

    @Override
    @Transactional
    public PurchaseResponse placeOrder(Purchase purchase) {

        Cart cart = purchase.getCart();

        String trackingNumber =
                UUID.randomUUID().toString();

        cart.setOrderTrackingNumber(trackingNumber);

        purchase.getCartItems().forEach(cart::add);

        cart.setCustomer(purchase.getCustomer());

        cartRepository.save(cart);

        return new PurchaseResponse(trackingNumber);
    }
}
