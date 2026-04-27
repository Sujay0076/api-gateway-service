package com.api.registry;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

@Service
public class ServiceRegistry {
	HashMap<String,String> map = new HashMap<>();
	 public ServiceRegistry() {
		 map.put("/api/auth","Auth_Servcie");
		 map.put("/api/user", "User_Service");
		 map.put("/api/metrics", "Metrics_Service");
	 }
	
	public String getService(String uri) {
		for(Map.Entry<String, String> entry : map.entrySet()) {
			if(uri.startsWith(entry.getKey())) {
				return entry.getValue();
			}
		}
		return "Invalid servcie";
	}
}
