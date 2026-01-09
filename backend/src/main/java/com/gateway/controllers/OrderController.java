package com.gateway.controllers;

import com.gateway.dto.OrderRequest;
import com.gateway.models.Merchant;
import com.gateway.models.Order;
import com.gateway.repositories.MerchantRepository;
import com.gateway.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {

    @Autowired private MerchantRepository merchantRepository;
    @Autowired private OrderService orderService;

    @PostMapping
    public ResponseEntity<Object> createOrder(
            @RequestHeader("X-Api-Key") String apiKey,
            @RequestHeader("X-Api-Secret") String apiSecret,
            @RequestBody OrderRequest request) {

        Optional<Merchant> merchantOpt = merchantRepository.findByApiKey(apiKey);
        
        if (merchantOpt.isEmpty() || !merchantOpt.get().getApiSecret().equals(apiSecret)) {
            return errorResponse("AUTHENTICATION_ERROR", "Invalid API credentials", HttpStatus.UNAUTHORIZED);
        }

        if (request.amount == null || request.amount < 100) {
            return errorResponse("BAD_REQUEST_ERROR", "Amount must be at least 100", HttpStatus.BAD_REQUEST);
        }

        Order order = new Order();
        order.setMerchantId(merchantOpt.get().getId()); // No more .toString() error
        order.setAmount(request.amount);
        order.setCurrency(request.currency == null ? "INR" : request.currency);

        return new ResponseEntity<>(orderService.saveOrder(order), HttpStatus.CREATED);
    }

    private ResponseEntity<Object> errorResponse(String code, String desc, HttpStatus status) {
        Map<String, Object> outer = new HashMap<>();
        Map<String, String> inner = new HashMap<>();
        inner.put("code", code);
        inner.put("description", desc);
        outer.put("error", inner);
        return new ResponseEntity<>(outer, status);
    }
}