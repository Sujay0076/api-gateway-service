package com.api.controller;

import java.util.HashMap;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.api.metrics.RequestMetricsService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@RequestMapping("/api/metrics")
@SecurityRequirement(name = "API-KEY")
@SecurityRequirement(name = "Client Id")
public class MetricsController {
	private RequestMetricsService requestMetricsService;
	public MetricsController(RequestMetricsService requestMetricsService) {
		this.requestMetricsService = requestMetricsService;
	}
	
	
	
	@GetMapping
	public ResponseEntity<?> getMetrics(){
		Map<String,Long> response = new HashMap<>();
	long allowedReqs= requestMetricsService.getAllowedRequests().get();
		long  totalReqs = requestMetricsService.getTotalRequests().get();
		long blockedReqs = requestMetricsService.getBlockedRequests().get();
		response.put("Total Requests",totalReqs);
		response.put("Allowed Requests", allowedReqs);
		response.put("Blocked Requests",blockedReqs);
		return ResponseEntity.ok().body(response);
	}
}
