package com.codingshuttle.spring_boot_practice;

import com.codingshuttle.spring_boot_practice.spring_prod_ready_features.clients.EmployeeRestClient;
import com.codingshuttle.spring_boot_practice.spring_rest.practice.dto.EmployeeDTO;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class EmployeeRestClientTest {

    @Autowired
    EmployeeRestClient employeeRestClient;

    @Test
    @Order(3)
    void testGetAllEmployees(){
        List<EmployeeDTO> employeeDTOList = employeeRestClient.getAllEmployees();

        for(var employeeDto: employeeDTOList){
            System.out.println(employeeDto);
        }
    }

    @Test
    @Order(2)
    void testGetEmployeeById(){
        System.out.println(employeeRestClient.getEmployeeById(1L));
    }

    @Test
    @Order(1)
    void testCreateEmployee(){
        EmployeeDTO employeeDTO = EmployeeDTO.builder()
                .name("Sachin Sharma")
                .role("ADMINN")
                .email("sachin@gmail.com")
                .age(30)
                .active(true)
                .build();
        EmployeeDTO savedEmployee = employeeRestClient.createEmployee(employeeDTO);
        System.out.println(savedEmployee);
    }
}
