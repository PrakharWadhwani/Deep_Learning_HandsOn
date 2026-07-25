package com.cognizant.week4.eureka;

// @EnableEurekaServer  -- requires spring-cloud-starter-netflix-eureka-server dependency
// @SpringBootApplication
// public class EurekaServerApplication {
//     public static void main(String[] args) {
//         SpringApplication.run(EurekaServerApplication.class, args);
//     }
// }

/**
 * Eureka Discovery Server Configuration Guide
 * =============================================
 * 
 * This is the Eureka Service Registry for microservice discovery.
 * 
 * Required Dependencies (pom.xml):
 *   - spring-cloud-starter-netflix-eureka-server
 *   - Spring Cloud BOM (2022.0.4 for Spring Boot 3.1.x)
 * 
 * Configuration (application.properties):
 *   server.port=8761
 *   spring.application.name=eureka-server
 *   eureka.client.register-with-eureka=false
 *   eureka.client.fetch-registry=false
 * 
 * To run: mvn spring-boot:run
 * Dashboard: http://localhost:8761
 * 
 * Each microservice registers itself by adding:
 *   - spring-cloud-starter-netflix-eureka-client dependency
 *   - eureka.client.service-url.defaultZone=http://localhost:8761/eureka/
 */
public class EurekaServerApplication {
    public static void main(String[] args) {
        System.out.println("Eureka Discovery Server would start on port 8761");
        System.out.println("Dashboard available at: http://localhost:8761");
        System.out.println("Note: Requires spring-cloud-starter-netflix-eureka-server dependency");
    }
}
