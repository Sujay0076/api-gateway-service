package com.api.authentication;

import org.springframework.stereotype.Service;

import com.api.service.ApiClientService;

import jakarta.servlet.http.HttpServletRequest;

@Service
public class ApiKeyAuthService {
	private ApiClientService apiClientService;
	public ApiKeyAuthService(ApiClientService apiClientService) {
		this.apiClientService = apiClientService;
	}
	
	public boolean authenticate(HttpServletRequest req) {
		String api_key = req.getHeader("X-API-KEY");
		
		if(apiClientService.isValidApiKey(api_key)) {
			return true;
		}
		else {
			return false;
		}
	}
}
