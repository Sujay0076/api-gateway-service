package com.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.api.entity.GatewayMetric;

@Repository
public interface GatewayMetricRepository extends JpaRepository<GatewayMetric, Long> {

}
