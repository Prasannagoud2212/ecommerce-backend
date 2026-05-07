package com.ecommerce.service;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.model.*;
import com.ecommerce.repository.*;

@Service
public class CartService {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CartItemRepository cartItemRepository;

    // ADD TO CART
    public Cart addToCart(
            Long userId,
            Long productId,
            Integer quantity) {

        User user =
                userRepository.findById(userId)
                        .orElseThrow();

        Product product =
                productRepository.findById(productId)
                        .orElseThrow();

        Cart cart =
                cartRepository.findByUserId(userId)
                        .orElseGet(() -> {

                            Cart newCart = new Cart();
                            newCart.setUser(user);
                            newCart.setItems(
                                    new ArrayList<>());

                            return cartRepository
                                    .save(newCart);
                        });

        CartItem item = new CartItem();

        item.setCart(cart);
        item.setProduct(product);
        item.setQuantity(quantity);

        cartItemRepository.save(item);

        cart.getItems().add(item);

        return cartRepository.save(cart);
    }

    // GET CART
    public Cart getCart(Long userId) {

        return cartRepository
                .findByUserId(userId)
                .orElseThrow();
    }
}