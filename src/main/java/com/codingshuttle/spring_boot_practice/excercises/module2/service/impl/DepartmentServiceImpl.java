package com.codingshuttle.spring_boot_practice.excercises.module2.service.impl;

import com.codingshuttle.spring_boot_practice.excercises.module2.dto.DepartmentDTO;
import com.codingshuttle.spring_boot_practice.excercises.module2.entity.Departments;
import com.codingshuttle.spring_boot_practice.excercises.module2.exception.ResourceNotFoundException;
import com.codingshuttle.spring_boot_practice.excercises.module2.repository.DepartmentsRepository;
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

    private final DepartmentsRepository departmentsRepository;
    private final ModelMapper modelMapper;

    @Override
    public DepartmentDTO getDepartmentById(Long id) {

        Departments department = departmentsRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Depart Not Found for Id: "+ id)
        );
        return modelMapper.map(department, DepartmentDTO.class);
    }

    @Override
    public List<DepartmentDTO> getAllDepartment() {
        List<Departments> departments = departmentsRepository.findAll();
        return departments.stream()
                .map( department -> modelMapper.map(department, DepartmentDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public DepartmentDTO createDepartment(DepartmentDTO departmentDTO) {
        Departments department = modelMapper.map(departmentDTO, Departments.class);
        Departments savedDepartment = departmentsRepository.save(department);
        return modelMapper.map(savedDepartment, DepartmentDTO.class);
    }

    @Override
    public DepartmentDTO updateDepartment(Long id, Map<String, Object> updates) {

        isValidDeparment(id);
        Departments department = departmentsRepository.findById(id).get();
        updates.forEach((field, value) -> {
                    Field fieldToBeUpdated = ReflectionUtils.getRequiredField(Departments.class, field);
                    fieldToBeUpdated.setAccessible(true);
                    ReflectionUtils.setField(fieldToBeUpdated, department, value);
                }
        );

        Departments savedDepartment = departmentsRepository.save(department);

        return modelMapper.map(savedDepartment, DepartmentDTO.class);
    }

    @Override
    public Boolean deleteDepartmentById(Long id) {
        isValidDeparment(id);
        departmentsRepository.deleteById(id);
        return true;
    }

    private void isValidDeparment(Long id) {
        boolean exists = departmentsRepository.existsById(id);
        if (!exists) throw new ResourceNotFoundException("Deparment Not Found for Id: "+ id);
    }
}
