package com.api.serviceImpl;

import org.springframework.stereotype.Service;

import com.api.entity.GatewayMetric;
import com.api.repository.GatewayMetricRepository;
import com.api.service.GatewayMetricService;

@Service
public class GatewayMetricServiceImpl implements GatewayMetricService {
	
	private GatewayMetricRepository gatewayMetricRepository;
	
	public GatewayMetricServiceImpl(GatewayMetricRepository gatewayMetricRepository) {
		this.gatewayMetricRepository = gatewayMetricRepository;
	}
	 @Override
	public GatewayMetric saveGatewayMetric(GatewayMetric gatewayMetric) {
		return gatewayMetricRepository.save(gatewayMetric);
	}
}
