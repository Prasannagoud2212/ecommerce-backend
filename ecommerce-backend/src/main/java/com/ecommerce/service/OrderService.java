package com.ecommerce.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.model.*;
import com.ecommerce.repository.*;

@Service
public class OrderService {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    // PLACE ORDER
    public Order placeOrder(Long userId) {

        Cart cart = cartRepository
                .findByUserId(userId)
                .orElseThrow();

        Order order = new Order();

        order.setUser(cart.getUser());
        order.setStatus("PLACED");
        order.setOrderDate(LocalDateTime.now());

        List<OrderItem> orderItems =
                new ArrayList<>();

        BigDecimal total =
                BigDecimal.ZERO;

        for(CartItem cartItem :
                cart.getItems()) {

            OrderItem item =
                    new OrderItem();

            item.setOrder(order);

            item.setProduct(
                    cartItem.getProduct());

            item.setQuantity(
                    cartItem.getQuantity());

            item.setPrice(
                    cartItem.getProduct()
                            .getPrice());

            orderItems.add(item);

            total = total.add(
                    cartItem.getProduct()
                            .getPrice()
                            .multiply(
                                    BigDecimal.valueOf(
                                            cartItem
                                                    .getQuantity()
                                    )
                            )
            );
        }

        order.setItems(orderItems);

        order.setTotalAmount(total);

        Order savedOrder =
                orderRepository.save(order);

        orderItemRepository.saveAll(
                orderItems);

        // CLEAR CART
        cart.getItems().clear();

        cartRepository.save(cart);

        return savedOrder;
    }

    // GET USER ORDERS
    public List<Order> getOrders(
            Long userId) {

        return orderRepository
                .findByUserId(userId);
    }
}