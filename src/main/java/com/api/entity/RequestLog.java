package com.api.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class RequestLog {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(nullable = false)
	private String traceId;
	@Column(nullable = false)
	private String uri;
	@Column(nullable = false)
	private String userIp;
	@Column(nullable = false)
	private int statusCode;
	@Column(nullable = false)
	private Long requestTime;
	@Column(nullable = false)
	private Long duration;
	public RequestLog() {
		super();
	}
	public RequestLog(Long id, String traceId, String uri, String userIp, int statusCode, Long requestTime,
			Long duration) {
		super();
		this.id = id;
		this.traceId = traceId;
		this.uri = uri;
		this.userIp = userIp;
		this.statusCode = statusCode;
		this.requestTime = requestTime;
		this.duration = duration;
	}
	public RequestLog(String traceId, String uri, String userIp, int statusCode, Long requestTime, Long duration) {
		super();
		this.traceId = traceId;
		this.uri = uri;
		this.userIp = userIp;
		this.statusCode = statusCode;
		this.requestTime = requestTime;
		this.duration = duration;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getTraceId() {
		return traceId;
	}
	public void setTraceId(String traceId) {
		this.traceId = traceId;
	}
	public String getUri() {
		return uri;
	}
	public void setUri(String uri) {
		this.uri = uri;
	}
	public String getUserIp() {
		return userIp;
	}
	public void setUserIp(String userIp) {
		this.userIp = userIp;
	}
	public int getStatusCode() {
		return statusCode;
	}
	public void setStatusCode(int statusCode) {
		this.statusCode = statusCode;
	}
	public Long getRequestTime() {
		return requestTime;
	}
	public void setRequestTime(Long requestTime) {
		this.requestTime = requestTime;
	}
	public Long getDuration() {
		return duration;
	}
	public void setDuration(Long duration) {
		this.duration = duration;
	}
	
	
}
