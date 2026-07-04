package com.example.SpringProjection.service.employee;

import com.example.SpringProjection.entity.Employee;
import com.example.SpringProjection.projection.EmployeeProjection;
import com.example.SpringProjection.projection.EmployeeShortInfoProjection;

public interface EmployeeService {

    Employee getEmployeeCommonInfo(Long id);

    EmployeeProjection getEmployeeProjectionInfo(Long id);

    EmployeeShortInfoProjection getEmployeeShortProjectionInfo(Long id);

    Long createEmployee(Employee employee);

    void deleteEmployee(Long id);

    void updateEmployee(Employee employee);
}
