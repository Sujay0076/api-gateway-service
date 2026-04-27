package com.api.metrics;

import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

@Service
public class RequestMetricsService {
	private AtomicLong totalRequests = new AtomicLong(0);
	private AtomicLong allowedRequests = new AtomicLong(0);
	private AtomicLong blockedRequests = new AtomicLong(0);
	public AtomicLong getTotalRequests() {
		return totalRequests;
	}
	public AtomicLong getAllowedRequests() {
		return allowedRequests;
	}
	public AtomicLong getBlockedRequests() {
		return blockedRequests;
	}
	
	
	public void incrementTotal() {
		totalRequests.incrementAndGet();
	}
	public void incrementAllowed() {
		allowedRequests.incrementAndGet();
	}
	public void incrementBlocked() {
		blockedRequests.incrementAndGet();
	}
	@Override
	public String toString() {
		return "RequestMetricsService [totalRequests=" + totalRequests + ", allowedRequests=" + allowedRequests
				+ ", blockedRequests=" + blockedRequests + "]";
	}	

}
