package com.api.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.api.entity.ApiClient;

@Repository
public interface ApiClientRepository extends JpaRepository<ApiClient, Long> {
	Optional<ApiClient> findByApiKey(String apiKey);
	boolean existsByApiKey(String apiKey);
}
