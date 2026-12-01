package com.codingshuttle.spring_boot_practice.excercises.module2.service;

import com.codingshuttle.spring_boot_practice.excercises.module2.dto.DepartmentDTO;
import jakarta.validation.Valid;

import java.util.List;
import java.util.Map;

public interface DepartmentService {
    DepartmentDTO getDepartmentById(Long id);

    List<DepartmentDTO> getAllDepartment();

    DepartmentDTO createDepartment(@Valid DepartmentDTO departmentDTO);

    DepartmentDTO updateDepartment(Long id, Map<String, Object> updates);

    Boolean deleteDepartmentById(Long id);
}
