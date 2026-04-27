package com.api.tracing;

import java.util.UUID;

import org.springframework.stereotype.Service;

@Service
public class TraceService {
	
	public String generateTraceId() {
		return UUID.randomUUID().toString();
	}
}
