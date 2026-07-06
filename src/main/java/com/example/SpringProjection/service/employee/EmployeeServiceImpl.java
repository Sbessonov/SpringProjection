package com.example.SpringProjection.service.employee;

import com.example.SpringProjection.entity.Employee;
import com.example.SpringProjection.projection.EmployeeProjection;
import com.example.SpringProjection.projection.EmployeeShortInfoProjection;
import com.example.SpringProjection.repository.EmployeeRepository;
import com.example.SpringProjection.service.department.DepartmentService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentService departmentService;


    @Override
    @Transactional(readOnly = true)
    public Employee getEmployee(Long id) {
        return employeeRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Employee not found"));
    }

    @Override
    @Transactional(readOnly = true)
    public EmployeeProjection getEmployeeProjectionInfo(Long id) {
        return employeeRepository.findProjectionById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public EmployeeShortInfoProjection getEmployeeShortProjectionInfo(Long id) {
        return employeeRepository.findShortProjectionById(id);
    }

    @Override
    @Transactional
    public Employee create(Employee employee) {
        return employeeRepository.save(employee);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (employeeRepository.existsById(id)) {
            employeeRepository.deleteById(id);
        }
    }

    @Override
    @Transactional
    public Employee update(Long id, Employee employee) {
        if (!employeeRepository.existsById(id)) {
            throw new EntityNotFoundException("Employee not found");
        }
        departmentService.getDepartment(employee.getDepartment().getId());


        return employeeRepository.save(employee);
    }
}
