package com.cognizant.week2.repository;

import com.cognizant.week2.entity.Employee;
import com.cognizant.week2.projection.EmployeeProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // Exercise 5: Query Methods
    List<Employee> findByDepartmentName(String departmentName);

    List<Employee> findBySalaryGreaterThan(Double salary);

    Optional<Employee> findByEmail(String email);

    // Exercise 5 & 10: Custom JPQL and Native Query
    @Query("SELECT e FROM Employee e WHERE e.name LIKE %:keyword%")
    List<Employee> searchByNameKeyword(@Param("keyword") String keyword);

    @Query(value = "SELECT * FROM employees WHERE salary >= :minSalary", nativeQuery = true)
    List<Employee> findHighEarnersNative(@Param("minSalary") Double minSalary);

    // Exercise 6: Pagination and Sorting
    Page<Employee> findAll(Pageable pageable);

    // Exercise 8: Projections
    List<EmployeeProjection> findByDepartmentNameOrderByNameAsc(String departmentName);
}
