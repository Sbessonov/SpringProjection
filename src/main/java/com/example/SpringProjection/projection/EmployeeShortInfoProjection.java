package com.example.SpringProjection.projection;

import org.springframework.beans.factory.annotation.Value;

public interface EmployeeShortInfoProjection {

    @Value("#{(target.firstName + ' ' + target.LastName + ' ' + target.department.name).toLowerCase()}")
    String getEmployeeNameAndDepartmentName();
}
