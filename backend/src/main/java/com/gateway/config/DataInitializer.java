package com.gateway.config;

import com.gateway.models.Merchant;
import com.gateway.repositories.MerchantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.util.UUID;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private MerchantRepository merchantRepository;

    @Override
    public void run(String... args) throws Exception {
        // EXACT credentials from your partner instructions
        String testEmail = "test@example.com";
        
        if (merchantRepository.findByApiKey("key_test_abc123").isEmpty()) {
            Merchant testMerchant = new Merchant();
            testMerchant.setId(UUID.fromString("550e8400-e29b-41d4-a716-446655440000"));
            testMerchant.setName("Test Merchant");
            testMerchant.setEmail(testEmail);
            testMerchant.setApiKey("key_test_abc123");
            testMerchant.setApiSecret("secret_test_xyz789");
            testMerchant.setActive(true);
            
            merchantRepository.save(testMerchant);
            System.out.println("✅ Test Merchant seeded successfully!");
        }
    }
}