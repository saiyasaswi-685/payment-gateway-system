package com.gateway.services;

import com.gateway.models.Order;
import com.gateway.repositories.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Random;

@Service
public class OrderService {
    @Autowired private OrderRepository orderRepository;

    public Order saveOrder(Order order) {
        // ID Requirement: order_ + 16 alphanumeric characters
        order.setId("order_" + generateAlphanumeric(16));
        order.setStatus("created");
        return orderRepository.save(order);
    }

    private String generateAlphanumeric(int length) {
        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder sb = new StringBuilder();
        Random random = new Random();
        for (int i = 0; i < length; i++) {
            sb.append(characters.charAt(random.nextInt(characters.length())));
        }
        return sb.toString();
    }
}