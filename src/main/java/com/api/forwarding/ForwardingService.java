package com.api.forwarding;

import org.springframework.stereotype.Service;

@Service
public class ForwardingService {
	public String forwardTo(String serviceName){
		if(serviceName.equalsIgnoreCase("user_service")) {
			return "forward to userController";
		}
		else if(serviceName.equalsIgnoreCase("auth_service")) {
			return "forward to AuthController";
		}
		else if(serviceName.equalsIgnoreCase("metrics_service")) {
			return "forward to Metrics Controller";
		}
		else {
			return "Invalid Service";
		}
	}
}
