package com.api.serviceImpl;

import org.springframework.stereotype.Service;

import com.api.entity.RequestLog;
import com.api.repository.RequestLogRepository;
import com.api.service.RequestLogService;

@Service
public class RequestLogServiceImpl implements RequestLogService {
	private RequestLogRepository requestLogRepository;
	 public RequestLogServiceImpl(RequestLogRepository requestLogRepository) {
		this.requestLogRepository = requestLogRepository;
	}
	@Override
	public RequestLog saveRequestLog(RequestLog requestLog) {
		return requestLogRepository.save(requestLog);
	}
}
