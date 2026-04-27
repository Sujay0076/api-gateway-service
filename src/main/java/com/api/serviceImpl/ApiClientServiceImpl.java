package com.api.serviceImpl;

import org.springframework.stereotype.Service;

import com.api.repository.ApiClientRepository;
import com.api.service.ApiClientService;

@Service
public class ApiClientServiceImpl implements ApiClientService {
	private ApiClientRepository apiClientRepository;
	
	public ApiClientServiceImpl(ApiClientRepository apiClientRepository) {
		this.apiClientRepository = apiClientRepository;
	}
	
	@Override
	public boolean isValidApiKey(String apikey) {
		return   apiClientRepository.findByApiKey(apikey).isPresent();
	}
}
