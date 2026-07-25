package com.cognizant.week2;

import com.cognizant.week2.entity.Employee;
import com.cognizant.week2.projection.EmployeeProjection;
import com.cognizant.week2.service.EmployeeService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import java.util.List;

@SpringBootApplication
@EnableJpaAuditing
public class EmployeeManagementApplication {

    public static void main(String[] args) {
        System.out.println("Starting Employee Management System Boot App...");
        SpringApplication.run(EmployeeManagementApplication.class, args);
    }

    @Bean
    public CommandLineRunner runDemonstration(EmployeeService employeeService) {
        return args -> {
            System.out.println("==================================================");
            System.out.println("Executing Employee Management System Hands-On (Exercises 1-10)");
            System.out.println("==================================================");

            // Exercise 1, 2, 4: Seed Data & CRUD Operations
            employeeService.saveEmployee("John Doe", "john@example.com", 75000.0, "Engineering");
            employeeService.saveEmployee("Jane Smith", "jane@example.com", 90000.0, "Engineering");
            employeeService.saveEmployee("Bob Johnson", "bob@example.com", 65000.0, "HR");
            employeeService.saveEmployee("Alice Brown", "alice@example.com", 85000.0, "Finance");

            System.out.println("[Exercise 4] Saved 4 Employees successfully.");

            // Exercise 5: Query Methods
            List<Employee> engEmployees = employeeService.getEmployeesByDept("Engineering");
            System.out.println("[Exercise 5] Employees in Engineering: " + engEmployees.size());
            engEmployees.forEach(e -> System.out.println(" - " + e.getName() + " ($" + e.getSalary() + ")"));

            // Exercise 6: Pagination and Sorting
            Page<Employee> paged = employeeService.getEmployeesPaged(0, 2, "salary");
            System.out.println("[Exercise 6] Page 1 (Top 2 Earners):");
            paged.getContent().forEach(e -> System.out.println(" - " + e.getName() + ": $" + e.getSalary()));

            // Exercise 7: Auditing Verification
            Employee sample = employeeService.getAllEmployees().get(0);
            System.out.println("[Exercise 7] Entity Auditing Created Date: " + sample.getCreatedDate());

            // Exercise 8: Projections
            List<EmployeeProjection> projections = employeeService.getEmployeeProjections("Engineering");
            System.out.println("[Exercise 8] Projections for Engineering:");
            projections.forEach(p -> System.out.println(" - Projection Name: " + p.getName() + ", Salary: $" + p.getSalary()));

            System.out.println("==================================================");
            System.out.println("Employee Management System Exercises Complete!");
            System.out.println("==================================================");
        };
    }
}
