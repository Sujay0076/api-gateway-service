package com.api.routing;

import org.springframework.stereotype.Service;

import com.api.registry.ServiceRegistry;

@Service
public class RoutingService {
	private final ServiceRegistry serviceRegistry;

	public RoutingService(ServiceRegistry serviceRegistry) {
		this.serviceRegistry = serviceRegistry;
	}
	
	public String resolveRoute(String uri) {
		return serviceRegistry.getService(uri);
	}
}
