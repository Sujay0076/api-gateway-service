package com.api.ratelimiter;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;

@Service
public class RateLimiterService {
	static final int LIMIT = 5;
	static final long Expiry_time = 60 * 1000;
	private Map<String, List<Long>> userRequests= new ConcurrentHashMap<>(); 
	public boolean allowedRequest(String userId) {
		if(userId == null) {
			return false;
		}
		long currentTime = System.currentTimeMillis();
		List<Long> timestamps = userRequests.getOrDefault(userId, new ArrayList<>());
		
		timestamps.removeIf((time -> (currentTime - time) > Expiry_time));
		
		if(timestamps.size() >= LIMIT) {
			return false;
		}
		
		timestamps.add(currentTime);
		
		userRequests.put(userId,timestamps);
		return true;
	}
}
