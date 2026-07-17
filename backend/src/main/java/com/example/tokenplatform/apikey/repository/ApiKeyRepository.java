package com.example.tokenplatform.apikey.repository;
import com.example.tokenplatform.apikey.entity.ApiKey;import java.util.Optional;import org.springframework.data.jpa.repository.JpaRepository;
public interface ApiKeyRepository extends JpaRepository<ApiKey,Long>{Optional<ApiKey> findByKeyHash(String hash);}

