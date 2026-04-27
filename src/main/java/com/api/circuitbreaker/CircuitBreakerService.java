package com.api.circuitbreaker;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;

@Service
public class CircuitBreakerService {
	
	Map<String,Integer> map = new ConcurrentHashMap<>();
	
	public void recordFailure(String service) {
		map.put(service, map.getOrDefault(service, 0)+1);
	}
	public boolean isAvailable(String service) {
		int failures = map.getOrDefault(service, 0);
		if(failures < 3) {
			return true;
		}
		else {
			return false;
		}
	}
}
