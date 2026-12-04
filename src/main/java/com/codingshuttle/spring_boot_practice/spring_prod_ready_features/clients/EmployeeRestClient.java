package com.codingshuttle.spring_boot_practice.spring_prod_ready_features.clients;


import com.codingshuttle.spring_boot_practice.spring_rest.practice.dto.EmployeeDTO;

import java.util.List;

public interface EmployeeRestClient {

    List<EmployeeDTO> getAllEmployees();
    EmployeeDTO getEmployeeById(Long id);
    EmployeeDTO createEmployee(EmployeeDTO employeeDTO);
}
