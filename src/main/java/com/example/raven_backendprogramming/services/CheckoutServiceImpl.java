package com.example.raven_backendprogramming.services;

import com.example.raven_backendprogramming.dao.CartRepository;
import com.example.raven_backendprogramming.dao.ExcursionRepository;
import com.example.raven_backendprogramming.entities.Cart;
import com.example.raven_backendprogramming.entities.CartItem;
import com.example.raven_backendprogramming.entities.Excursion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Service
public class CheckoutServiceImpl implements CheckoutService {

    private CartRepository cartRepository;
    private ExcursionRepository excursionRepository;

    @Autowired
    public CheckoutServiceImpl(CartRepository cartRepository,
                               ExcursionRepository excursionRepository) {
        this.cartRepository = cartRepository;
        this.excursionRepository = excursionRepository;
    }

    @Override
    @Transactional
    public PurchaseResponse placeOrder(Purchase purchase) {

        Cart cart = purchase.getCart();

        cart.setId(null);

        String trackingNumber = UUID.randomUUID().toString();

        cart.setOrderTrackingNumber(trackingNumber);

        for (CartItem cartItem : purchase.getCartItems()) {

            Set<Excursion> managedExcursions = new HashSet<>();

            for (Excursion excursion : cartItem.getExcursions()) {
                Excursion managedExcursion =
                        excursionRepository.findByExcursionTitleAndVacationId(
                                excursion.getExcursion_title(),
                                cartItem.getVacation().getId()
                        );

                if (managedExcursion == null) {
                    throw new RuntimeException(
                            "Excursion not found: " + excursion.getExcursion_title()
                    );
                }

                managedExcursions.add(managedExcursion);
            }

            cartItem.setExcursions(managedExcursions);

            cart.add(cartItem);
        }

        cart.setCustomer(purchase.getCustomer());

        cartRepository.save(cart);

        return new PurchaseResponse(trackingNumber);
    }
}
