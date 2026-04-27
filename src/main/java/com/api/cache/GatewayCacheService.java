package com.api.cache;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;

@Service
public class GatewayCacheService {
	Map<String,String> cache = new ConcurrentHashMap<>();
	
	public void cacheUpdate(String uri,String response) {
		cache.putIfAbsent(uri, response);
	}
	public String getResponseFromCache(String uri) {
			return cache.get(uri);
	}
	public boolean contains(String uri) {
		return cache.containsKey(uri);
	}
}
