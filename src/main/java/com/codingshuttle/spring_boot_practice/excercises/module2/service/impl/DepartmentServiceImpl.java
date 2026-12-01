package com.codingshuttle.spring_boot_practice.excercises.module2.service.impl;

import com.codingshuttle.spring_boot_practice.excercises.module2.dto.DepartmentDTO;
import com.codingshuttle.spring_boot_practice.excercises.module2.entity.Department;
import com.codingshuttle.spring_boot_practice.excercises.module2.exception.ResourceNotFoundException;
import com.codingshuttle.spring_boot_practice.excercises.module2.repository.DepartmentRepository;
import com.codingshuttle.spring_boot_practice.excercises.module2.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.util.ReflectionUtils;
import org.springframework.stereotype.Service;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final ModelMapper modelMapper;

    @Override
    public DepartmentDTO getDepartmentById(Long id) {

        Department department = departmentRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Department Not Found for Id: "+ id)
        );
        return modelMapper.map(department, DepartmentDTO.class);
    }

    @Override
    public List<DepartmentDTO> getAllDepartment() {
        List<Department> departments = departmentRepository.findAll();
        return departments.stream()
                .map( department -> modelMapper.map(department, DepartmentDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public DepartmentDTO createDepartment(DepartmentDTO departmentDTO) {
        Department department = modelMapper.map(departmentDTO, Department.class);
        Department savedDepartment = departmentRepository.save(department);
        return modelMapper.map(savedDepartment, DepartmentDTO.class);
    }

    @Override
    public DepartmentDTO updateDepartment(Long id, Map<String, Object> updates) {

        isValidDeparment(id);
        Department department = departmentRepository.findById(id).get();
        updates.forEach((field, value) -> {
                    Field fieldToBeUpdated = ReflectionUtils.getRequiredField(Department.class, field);
                    fieldToBeUpdated.setAccessible(true);
                    ReflectionUtils.setField(fieldToBeUpdated, department, value);
                }
        );

        Department savedDepartment = departmentRepository.save(department);

        return modelMapper.map(savedDepartment, DepartmentDTO.class);
    }

    @Override
    public Boolean deleteDepartmentById(Long id) {
        isValidDeparment(id);
        departmentRepository.deleteById(id);
        return true;
    }

    private void isValidDeparment(Long id) {
        boolean exists = departmentRepository.existsById(id);
        if (!exists) throw new ResourceNotFoundException("Deparment Not Found for Id: "+ id);
    }
}
