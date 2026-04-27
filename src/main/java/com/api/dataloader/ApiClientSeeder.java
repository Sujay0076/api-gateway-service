package com.api.dataloader;

import java.time.LocalDateTime;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.api.entity.ApiClient;
import com.api.repository.ApiClientRepository;

@Component
public class ApiClientSeeder implements CommandLineRunner {
	private ApiClientRepository apiClientRepository;
	
	public ApiClientSeeder(ApiClientRepository apiClientRepository) {
		this.apiClientRepository = apiClientRepository;
	}
	
	@Override
	public void run(String... args) throws Exception {
		String apiKey = "SMART_GATEWAY_123";
		if(!apiClientRepository.existsByApiKey(apiKey)) {
			apiClientRepository.save(new ApiClient("Internal Client","SMART_GATEWAY_123",LocalDateTime.now(),true));
		}
		
	}
	
	

}
