package com.cognizant.week4.resilience;

/**
 * Resilience4j Circuit Breaker Configuration
 * ============================================
 * 
 * Required Dependencies (pom.xml):
 *   - spring-cloud-starter-circuitbreaker-resilience4j
 * 
 * Configuration (application.properties):
 *   resilience4j.circuitbreaker.instances.loanService.registerHealthIndicator=true
 *   resilience4j.circuitbreaker.instances.loanService.slidingWindowSize=10
 *   resilience4j.circuitbreaker.instances.loanService.minimumNumberOfCalls=5
 *   resilience4j.circuitbreaker.instances.loanService.failureRateThreshold=50
 *   resilience4j.circuitbreaker.instances.loanService.waitDurationInOpenState=10s
 *   resilience4j.circuitbreaker.instances.loanService.permittedNumberOfCallsInHalfOpenState=3
 * 
 * Usage example with @CircuitBreaker annotation:
 */

// import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class LoanServiceClient {

    private final RestTemplate restTemplate;

    public LoanServiceClient() {
        this.restTemplate = new RestTemplate();
    }

    // @CircuitBreaker(name = "loanService", fallbackMethod = "fallbackLoanInfo")
    public String getLoanInfo(String loanId) {
        return restTemplate.getForObject("http://localhost:8082/loans/" + loanId, String.class);
    }

    public String fallbackLoanInfo(String loanId, Exception ex) {
        return "{\"status\":\"FALLBACK\",\"message\":\"Loan service is temporarily unavailable. Please retry later.\",\"loanId\":\"" + loanId + "\"}";
    }
}
