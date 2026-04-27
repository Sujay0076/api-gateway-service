package com.api.filter;

import java.io.IOException;
import java.time.LocalDateTime;

import org.slf4j.Logger;
import org.springframework.stereotype.Component;

import com.api.authentication.ApiKeyAuthService;
import com.api.cache.GatewayCacheService;
import com.api.circuitbreaker.CircuitBreakerService;
import com.api.dto.APIResponse;
import com.api.entity.GatewayMetric;
import com.api.entity.RequestLog;
import com.api.forwarding.ForwardingService;
import com.api.metrics.RequestMetricsService;
import com.api.ratelimiter.RateLimiterService;
import com.api.routing.RoutingService;
import com.api.service.GatewayMetricService;
import com.api.service.RequestLogService;
import com.api.tracing.TraceService;
import com.api.validation.RequestValidationService;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.fasterxml.jackson.databind.ObjectMapper;

@Component
public class GatewayFilter implements Filter { 
		private RateLimiterService rateLimiterService;
		private ApiKeyAuthService apiKeyAuthService;
		private RequestMetricsService requestMetricsService;
		private RoutingService routingService;
		private ForwardingService forwardingService;
		private RequestValidationService requestValidationService;
		private TraceService traceService;
		private GatewayCacheService gatewayCacheService;
		private CircuitBreakerService circuitBreakerService;
		private RequestLogService requestLogService;
		private GatewayMetricService gatewayMetricService;
		
		//constructor injection
		public GatewayFilter(RateLimiterService rateLimiterService,
							RequestMetricsService requestMetricsService,
							RoutingService routingService,
							ForwardingService forwardingService,
							RequestValidationService requestValidationService,
							ApiKeyAuthService apiKeyAuthService,
							TraceService traceService,
							GatewayCacheService gatewayCacheService,
							CircuitBreakerService circuitBreakerService,
							RequestLogService requestLogService,
							GatewayMetricService gatewayMetricService) {
			
			this.rateLimiterService = rateLimiterService;
			this.routingService = routingService;
			this.requestMetricsService = requestMetricsService;
			this.forwardingService = forwardingService;
			this.requestValidationService = requestValidationService;
			this.apiKeyAuthService = apiKeyAuthService;
			this.traceService = traceService;
			this.gatewayCacheService = gatewayCacheService;
			this.circuitBreakerService = circuitBreakerService;
			this.requestLogService = requestLogService;
			this.gatewayMetricService = gatewayMetricService;
		}
		
		//creation of object Mapper for convert the normal data to Json format
		ObjectMapper mapper = new ObjectMapper();
		
		Logger logger = org.slf4j.LoggerFactory.getLogger(GatewayFilter.class);
		
		
		@Override
		public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
				throws IOException, ServletException {
			
			
			HttpServletRequest req = (HttpServletRequest) request;
			HttpServletResponse res = (HttpServletResponse) response;
			String traceId = traceService.generateTraceId();
			long startTime = System.currentTimeMillis();
			long endTime =0;
			
			requestMetricsService.incrementTotal();
			
			String uri = req.getRequestURI();
			if(uri.contains("/swagger-ui") || uri.contains("/v3/api-docs")) {
					    chain.doFilter(request, response);
					    return;
			}
			
			String userId = req.getRemoteAddr();
			
			logger.info("[{}] Incoming Request URI: {}",traceId,uri);
			 
			boolean isAllowed = false;
			
			//validation of request
			try {
				if(requestValidationService.isValid(req)) {
					if(apiKeyAuthService.authenticate(req)) {
						if(gatewayCacheService.contains(uri)) {
							try {
								jsonResponse(200, gatewayCacheService.getResponseFromCache(uri), System.currentTimeMillis(), "application/json", req, res);
//								logger.info("[{}] cache response {}",traceId,cacheRes);
								return;
							}
							catch(Exception e) {
								e.printStackTrace();
							}
						}
						else {
							gatewayCacheService.cacheUpdate(uri, "CACHED RESPONSE FOR " + uri);
							isAllowed = rateLimiterService.allowedRequest(userId);
						}
						
					}
					else {
						try {
							jsonResponse(401, "unauthorized", System.currentTimeMillis(),"application/json", req, res);
							return;
						}
						catch(Exception e) {
							
						}
					}
				}
				else {
					try {
						jsonResponse(400,"Bad requests",System.currentTimeMillis(),"application/json",req,res);
						return;
					}
					catch(Exception e) {
						e.printStackTrace();
					}
					
				}
				
				
				
				
			
				
				//checking request by using rate limiter
				if(isAllowed) {
					requestMetricsService.incrementAllowed();
					String service = routingService.resolveRoute(uri);
					logger.info("[{}] Routing Request to :{}",traceId,service);
					
					if(circuitBreakerService.isAvailable(service)) {
						try {
							String controller= forwardingService.forwardTo(service);
							logger.info("[{}] Forwarding request to :{}",traceId,controller);
							chain.doFilter(request, response);	
						}
						catch(Exception e) {
							circuitBreakerService.recordFailure(service);
							try {
							jsonResponse(500, "Service failed", System.currentTimeMillis(),"application/json", req, res);
							}
							catch(Exception ex) {
								ex.printStackTrace();
							}
							return;
						}
					}
					else {
						try {
							
							jsonResponse(503, "Service temporarily unavailable", System.currentTimeMillis(), "application/json", req, res);
							
						}
						catch(Exception e) {
							e.printStackTrace();
						}
						
						return;
					}
					endTime = System.currentTimeMillis();
				}
				else {
					requestMetricsService.incrementBlocked();
					try {
						jsonResponse(429,"To many requests",System.currentTimeMillis(),"application/json",req,res);
					} catch (Exception e) {
						e.printStackTrace();
					}
					
					return;
				}
				logger.info("[{}] Request completed in {} ms",traceId,endTime-startTime);
			}
			catch(Exception e) {
				e.printStackTrace();
			}
			finally {
				endTime = System.currentTimeMillis();
				requestLogService.saveRequestLog(new RequestLog(traceId,uri,userId,res.getStatus(),startTime,endTime-startTime));
				gatewayMetricService.saveGatewayMetric(new GatewayMetric(requestMetricsService.getAllowedRequests().get(),requestMetricsService.getBlockedRequests().get(),LocalDateTime.now()));
			}
			
			
			
			
		}
		
	    public void jsonResponse(int status,String message,long time,String contentType,HttpServletRequest req,HttpServletResponse res) throws Exception{
			res.setStatus(status);
			res.setContentType(contentType);
			APIResponse apiResponse = new APIResponse(status,message,time);
			String json = mapper.writeValueAsString(apiResponse);
			res.getWriter().write(json);
		}
		
		
}
