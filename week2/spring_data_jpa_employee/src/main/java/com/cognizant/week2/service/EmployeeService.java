package com.cognizant.week2.service;

import com.cognizant.week2.entity.Department;
import com.cognizant.week2.entity.Employee;
import com.cognizant.week2.projection.EmployeeProjection;
import com.cognizant.week2.repository.DepartmentRepository;
import com.cognizant.week2.repository.EmployeeRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    public EmployeeService(EmployeeRepository employeeRepository, DepartmentRepository departmentRepository) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
    }

    @Transactional
    public Department createDepartment(String name) {
        return departmentRepository.save(new Department(name));
    }

    @Transactional
    public Employee saveEmployee(String name, String email, Double salary, String deptName) {
        Department dept = departmentRepository.findByName(deptName)
                .orElseGet(() -> departmentRepository.save(new Department(deptName)));
        return employeeRepository.save(new Employee(name, email, salary, dept));
    }

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    public List<Employee> getEmployeesByDept(String deptName) {
        return employeeRepository.findByDepartmentName(deptName);
    }

    public Page<Employee> getEmployeesPaged(int page, int size, String sortBy) {
        return employeeRepository.findAll(PageRequest.of(page, size, Sort.by(sortBy).descending()));
    }

    public List<EmployeeProjection> getEmployeeProjections(String deptName) {
        return employeeRepository.findByDepartmentNameOrderByNameAsc(deptName);
    }
}
