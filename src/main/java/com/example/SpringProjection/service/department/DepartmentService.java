package com.example.SpringProjection.service.department;

import com.example.SpringProjection.entity.Department;

public interface DepartmentService {

    Department getDepartment(Long id);

    Department update(Long id, Department department);

    Department create(Department department);

    void delete(Long id);

}
