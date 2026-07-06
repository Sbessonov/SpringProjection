package com.example.SpringProjection;

import com.example.SpringProjection.entity.Department;
import com.example.SpringProjection.entity.Employee;
import com.example.SpringProjection.projection.EmployeeProjection;
import com.example.SpringProjection.projection.EmployeeShortInfoProjection;
import com.example.SpringProjection.repository.DepartmentRepository;
import com.example.SpringProjection.repository.EmployeeRepository;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;


import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;


@DataJpaTest
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class EmployeeRepositoryTest {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    @BeforeAll
    public void init() {
        Department it = new Department(null, "Dev");
        departmentRepository.save(it);
        employeeRepository.save(
                new Employee(null, "Иван", "Иванов", "джун", BigDecimal.ONE, it)
        );
    }


    @Test
    public void getCommonEmployee() {
        Employee employee = employeeRepository.findById(1L).orElseThrow();
        assertEquals("Иван", employee.getFirstName());
    }


    @Test
    public void getEmployeeProjection()  {
        EmployeeProjection employee = employeeRepository.findProjectionById(1L);
        assertEquals("Иван Иванов", employee.getFullName());
        assertEquals("джун", employee.getPosition());
        assertEquals("Dev", employee.getDepartmentName());
    }

    @Test
    public void getEmployeeDetailedProjection() {
        EmployeeShortInfoProjection employee = employeeRepository.findShortProjectionById(1L);
        assertEquals("иван иванов dev", employee.getEmployeeNameAndDepartmentName());
    }

}
