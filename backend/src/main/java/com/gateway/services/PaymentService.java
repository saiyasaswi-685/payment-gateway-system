package com.gateway.services;

import com.gateway.models.Payment;
import com.gateway.repositories.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.security.SecureRandom;
import java.util.List;
import java.util.UUID;

@Service
public class PaymentService {
    @Autowired private PaymentRepository paymentRepository;

    @Value("${TEST_MODE:false}") private boolean testMode;
    @Value("${TEST_PAYMENT_SUCCESS:true}") private boolean testSuccess;
    @Value("${TEST_PROCESSING_DELAY:1000}") private int testDelay;

    public Payment processPayment(Payment payment) {
        payment.setId("pay_" + generateAlphanumeric(16));
        payment.setStatus("processing"); // MUST start as processing
        paymentRepository.save(payment);

        try {
            // Simulate Bank Processing
            int delay = testMode ? testDelay : (5000 + new SecureRandom().nextInt(5000));
            Thread.sleep(delay);
            
            // Determine Outcome
            boolean success = testMode ? testSuccess : (new SecureRandom().nextDouble() < 0.95);
            payment.setStatus(success ? "success" : "failed");
            if (!success) {
                payment.setErrorCode("PAYMENT_FAILED");
            }
        } catch (InterruptedException e) {
            payment.setStatus("failed");
        }
        
        return paymentRepository.save(payment);
    }

    // --- ADD THIS METHOD TO FIX THE RED ERROR IN CONTROLLER ---
    public List<Payment> getPaymentsByMerchant(UUID merchantId) {
        return paymentRepository.findByMerchantId(merchantId);
    }

    private String generateAlphanumeric(int len) {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        SecureRandom rnd = new SecureRandom();
        StringBuilder sb = new StringBuilder(len);
        for (int i = 0; i < len; i++) sb.append(chars.charAt(rnd.nextInt(chars.length())));
        return sb.toString();
    }
}