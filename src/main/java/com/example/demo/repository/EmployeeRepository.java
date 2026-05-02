package com.example.demo.repository;

import com.example.demo.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    
    // Custom query method performing an inner join between Employee and Department
    @Query("SELECT e FROM Employee e JOIN e.department d")
    List<Employee> findAllEmployeesWithDepartments();
}
