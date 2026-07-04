package com.example.SpringProjection.repository;

import com.example.SpringProjection.entity.Employee;
import com.example.SpringProjection.projection.EmployeeProjection;
import com.example.SpringProjection.projection.EmployeeShortInfoProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    Page<EmployeeProjection> findByDepartmentId(Long departmentId, Pageable pageable);
    Page<EmployeeShortInfoProjection> findShortProjectionsById(Long departmentId, Pageable pageable);

    EmployeeProjection findProjectionById(Long departmentId);
    EmployeeShortInfoProjection findShortProjectionById(Long id);


}
