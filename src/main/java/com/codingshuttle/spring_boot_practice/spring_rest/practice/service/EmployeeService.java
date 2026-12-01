package com.codingshuttle.spring_boot_practice.spring_rest.practice.service;

import com.codingshuttle.spring_boot_practice.spring_rest.practice.dto.EmployeeDTO;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface EmployeeService {

    Optional<EmployeeDTO> getEmployeeById(Long id);
    List<EmployeeDTO> getAllEmployees();
    EmployeeDTO createEmployee(EmployeeDTO employeeDTO);
    EmployeeDTO updateEmployeeById(Long employeeId, EmployeeDTO employeeDTO);
    boolean deleteEmployeeById(Long employeeId);
    EmployeeDTO updatePartialEmployeeById(Long employeeId, Map<String, Object> updates);
}
