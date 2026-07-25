package com.cognizant.week4.gateway;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

/**
 * API Gateway with Logging Filter
 * =================================
 * 
 * Required Dependencies (pom.xml):
 *   - spring-cloud-starter-gateway
 *   - spring-cloud-starter-netflix-eureka-client
 * 
 * This filter logs all incoming requests through the API Gateway.
 */
@Component
public class LoggingFilter implements GlobalFilter {

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        System.out.println("[API Gateway] Incoming Request: " 
            + exchange.getRequest().getMethod() 
            + " " + exchange.getRequest().getURI());
        return chain.filter(exchange);
    }
}
