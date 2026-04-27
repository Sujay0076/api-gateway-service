package com.api.entity;

import java.time.LocalDateTime;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class GatewayMetric {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private Long allowedRequests;
	private Long blockedRequest;
	private LocalDateTime timestamp;
	public GatewayMetric() {
		super();
	}
	public GatewayMetric(Long allowedRequests, Long blockedRequest, LocalDateTime timestamp) {
		super();
		this.allowedRequests = allowedRequests;
		this.blockedRequest = blockedRequest;
		this.timestamp = timestamp;
	}
	public GatewayMetric(Long id, Long allowedRequests, Long blockedRequest, LocalDateTime timestamp) {
		super();
		this.id = id;
		this.allowedRequests = allowedRequests;
		this.blockedRequest = blockedRequest;
		this.timestamp = timestamp;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Long getAllowedRequests() {
		return allowedRequests;
	}
	public void setAllowedRequests(Long allowedRequests) {
		this.allowedRequests = allowedRequests;
	}
	public Long getBlockedRequest() {
		return blockedRequest;
	}
	public void setBlockedRequest(Long blockedRequest) {
		this.blockedRequest = blockedRequest;
	}
	public LocalDateTime getTimestamp() {
		return timestamp;
	}
	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}
	
	
	
}
