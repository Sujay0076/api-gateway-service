package com.api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;

//import com.api.filter.GatewayFilter;

@RestController
@RequestMapping("/api/test")
@SecurityRequirement(name = "API-KEY")
@SecurityRequirement(name = "Client Id")
public class TestController {
//	private GatewayFilter gatewayFilter;
//	
//	public TestController(GatewayFilter gatewayFilter) {
//		this.gatewayFilter = gatewayFilter;
//	}
	
	@GetMapping
	public String testingAPI() {
		return "/api/test";
	}

}
