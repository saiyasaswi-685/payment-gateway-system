package com.gateway.dto;

import java.util.Map;

/**
 * This Data Transfer Object (DTO) is used to capture payment details
 * from the request body. All fields must be public for Spring to 
 * map the JSON data correctly.
 */
public class PaymentRequest {
    // Basic Payment Info
    public String order_id;
    public String method; // "upi" or "card"
    
    // UPI Specific Field
    public String vpa;
    
    // Card Specific Fields
    public String card_number;
    public String card_exp_month;
    public String card_exp_year;
    public String card_cvv;
    
    // Optional notes
    public Map<String, Object> notes;
}