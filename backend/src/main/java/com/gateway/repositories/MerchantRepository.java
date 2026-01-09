package com.gateway.repositories;

import com.gateway.models.Merchant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;
import java.util.Optional;

@Repository
public interface MerchantRepository extends JpaRepository<Merchant, UUID> {
    // This method name must be EXACTLY findByApiKey
    Optional<Merchant> findByApiKey(String apiKey);
}