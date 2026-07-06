package com.example.SpringProjection.service.employee;

import com.example.SpringProjection.entity.Employee;
import com.example.SpringProjection.projection.EmployeeProjection;
import com.example.SpringProjection.projection.EmployeeShortInfoProjection;

public interface EmployeeService {

    EmployeeProjection getEmployeeProjectionInfo(Long id);

    EmployeeShortInfoProjection getEmployeeShortProjectionInfo(Long id);

    Employee getEmployee(Long id);

    Employee create(Employee employee);

    Employee update(Long id, Employee employee);

    void delete(Long id);


}
