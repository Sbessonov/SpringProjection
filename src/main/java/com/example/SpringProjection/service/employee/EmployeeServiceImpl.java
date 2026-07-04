package com.example.SpringProjection.service.employee;

import com.example.SpringProjection.entity.Employee;
import com.example.SpringProjection.projection.EmployeeProjection;
import com.example.SpringProjection.projection.EmployeeShortInfoProjection;
import com.example.SpringProjection.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;


    @Override
    public Employee getEmployeeCommonInfo(Long id) {
        return employeeRepository.findById(id).orElseThrow();
    }

    @Override
    public EmployeeProjection getEmployeeProjectionInfo(Long id) {
        return employeeRepository.findProjectionById(id);
    }

    @Override
    public EmployeeShortInfoProjection getEmployeeShortProjectionInfo(Long id) {
        return employeeRepository.findShortProjectionById(id);
    }

    @Override
    public Long createEmployee(Employee employee) {
        return employeeRepository.save(employee).getId();
    }

    @Override
    public void deleteEmployee(Long id) {
        if (employeeRepository.existsById(id)) {
            employeeRepository.deleteById(id);
        }
    }

    @Override
    public void updateEmployee(Employee employee) {
        Employee employeeFromDb = employeeRepository.findById(employee.getId()).orElseThrow();
        employeeFromDb.setFirstName(employee.getFirstName());
        employeeFromDb.setLastName(employee.getLastName());
        employeeFromDb.setPosition(employee.getPosition());
        employeeFromDb.setDepartmentId(employee.getDepartmentId());
    }
}
