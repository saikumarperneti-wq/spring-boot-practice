package com.codingshuttle.spring_boot_practice.spring_prod_ready_features.clients.impl;

import com.codingshuttle.spring_boot_practice.excercises.module2.exception.ResourceNotFoundException;
import com.codingshuttle.spring_boot_practice.spring_prod_ready_features.clients.EmployeeRestClient;
import com.codingshuttle.spring_boot_practice.spring_rest.practice.dto.EmployeeDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeRestClientImpl implements EmployeeRestClient {

    private final RestClient restClient;

    @Override
    public List<EmployeeDTO> getAllEmployees() {

        try {
            return restClient.get()
                   .uri("employees")
                   .retrieve()
                   .body(new ParameterizedTypeReference<>() {
                   });
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public EmployeeDTO getEmployeeById(Long id) {

        return restClient.get()
                .uri("employees/{employeeId}", id)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError, (req, res) -> {
                    System.out.println("Resource Not Found Error >>> "+ new String(res.getBody().readAllBytes()));
                    throw new ResourceNotFoundException("Resource not found");
                })
                .body(EmployeeDTO.class);
    }

    @Override
    public EmployeeDTO createEmployee(EmployeeDTO employeeDTO) {
        return restClient.post()
                .uri("employees")
                .body(employeeDTO)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError, (req, res) -> {
                    System.out.println("Bad Request Error >>> "+ new String(res.getBody().readAllBytes()));
                    throw new RuntimeException("Resource not found");
                })
                .body(EmployeeDTO.class);
    }
}
