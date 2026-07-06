package com.example.SpringProjection.service.department;

import com.example.SpringProjection.entity.Department;
import com.example.SpringProjection.repository.DepartmentRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;

    @Override
    @Transactional(readOnly = true)
    public Department getDepartment(Long id) {
        return departmentRepository.findById(id).orElseThrow(
                () -> new EntityNotFoundException("Department:" + id + " is not found")
        );
    }

    @Override
    @Transactional
    public Department update(Long id, Department department) {
        getDepartment(id);
        return departmentRepository.save(department);
    }

    @Override
    @Transactional
    public Department create(Department department) {
        return departmentRepository.save(department);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (departmentRepository.existsById(id)) {
            departmentRepository.deleteById(id);
        }
    }
}
