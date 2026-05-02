package com.example.demo.service;

import com.example.demo.entity.Department;
import com.example.demo.entity.Employee;
import com.example.demo.repository.EmployeeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class EmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeService employeeService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testGetAllEmployees() {
        List<Employee> list = new ArrayList<>();
        Department dept = new Department("IT");
        Employee emp = new Employee("John", "john@test.com", dept);
        list.add(emp);

        when(employeeRepository.findAllEmployeesWithDepartments()).thenReturn(list);

        List<Employee> result = employeeService.getAllEmployees();

        assertEquals(1, result.size());
        assertEquals("John", result.get(0).getName());
        verify(employeeRepository, times(1)).findAllEmployeesWithDepartments();
    }

    @Test
    public void testSaveEmployee() {
        Department dept = new Department("IT");
        Employee emp = new Employee("Jane", "jane@test.com", dept);

        when(employeeRepository.save(emp)).thenReturn(emp);

        Employee savedEmployee = employeeService.saveEmployee(emp);

        assertNotNull(savedEmployee);
        assertEquals("Jane", savedEmployee.getName());
        verify(employeeRepository, times(1)).save(emp);
    }

    @Test
    public void testGetEmployeeById() {
        Department dept = new Department("IT");
        Employee emp = new Employee("Jack", "jack@test.com", dept);
        emp.setId(1L);

        when(employeeRepository.findById(1L)).thenReturn(Optional.of(emp));

        Employee found = employeeService.getEmployeeById(1L);

        assertNotNull(found);
        assertEquals("Jack", found.getName());
    }
}
