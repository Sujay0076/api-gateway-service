package com.api.entity;

import java.time.LocalDateTime;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class ApiClient {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false)
	private String clientName;
	@Column(nullable = false)
	private String apiKey;
	private LocalDateTime createdAt;
	private boolean isActive;
	public ApiClient() {
		super();
	}
	public ApiClient(Long id, String clientName, String apiKey, LocalDateTime createdAt, boolean isActive) {
		super();
		this.id = id;
		this.clientName = clientName;
		this.apiKey = apiKey;
		this.createdAt = createdAt;
		this.isActive = isActive;
	}
	public ApiClient(String clientName, String apiKey, LocalDateTime createdAt, boolean isActive) {
		super();
		this.clientName = clientName;
		this.apiKey = apiKey;
		this.createdAt = createdAt;
		this.isActive = isActive;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getClientName() {
		return clientName;
	}
	public void setClientName(String clientName) {
		this.clientName = clientName;
	}
	public String getApiKey() {
		return apiKey;
	}
	public void setApiKey(String apiKey) {
		this.apiKey = apiKey;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	public boolean isActive() {
		return isActive;
	}
	public void setActive(boolean isActive) {
		this.isActive = isActive;
	}
	
	
	
	
}
