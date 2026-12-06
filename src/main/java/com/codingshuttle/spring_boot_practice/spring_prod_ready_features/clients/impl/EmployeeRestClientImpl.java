package com.codingshuttle.spring_boot_practice.spring_prod_ready_features.clients.impl;

import com.codingshuttle.spring_boot_practice.excercises.module2.exception.ResourceNotFoundException;
import com.codingshuttle.spring_boot_practice.spring_prod_ready_features.clients.EmployeeRestClient;
import com.codingshuttle.spring_boot_practice.spring_rest.practice.dto.EmployeeDTO;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
//@RequiredArgsConstructor
public class EmployeeRestClientImpl implements EmployeeRestClient {

    private final RestClient restClient;
    private Logger logger = LoggerFactory.getLogger(EmployeeRestClientImpl.class);

    public EmployeeRestClientImpl(@Qualifier("employeeRestClient")
                                  RestClient restClient) {
        this.restClient = restClient;
    }

    @Override
    public List<EmployeeDTO> getAllEmployees() {
        logger.trace("EmployeeRestClientImpl:: getAllEmployees :: {}");
        try {
            return restClient.get()
                   .uri("employees")
                   .retrieve()
                   .body(new ParameterizedTypeReference<>() {
                   });
        } catch (Exception e) {
            logger.error("Error in EmployeeRestClientImpl:: getAllEmployees :: {}", e.getLocalizedMessage());
            throw new RuntimeException(e);
        }
    }

    @Override
    public EmployeeDTO getEmployeeById(Long id) {
        logger.trace("EmployeeRestClientImpl:: getEmployeeById :: Entered the method execution -> employeeId: {}", id);

        try {
            return restClient.get()
                    .uri("employees/{employeeId}", id)
                    .retrieve()
                    .onStatus(HttpStatusCode::is4xxClientError, (req, res) -> {
                        logger.debug("EmployeeRestClientImpl:: getEmployeeById:: Resource not found Error occurred");
                        logger.error("EmployeeRestClientImpl:: getEmployeeById :: {}",
                                new String(res.getBody().readAllBytes()));
                        throw new ResourceNotFoundException("Resource not found");
                    })
                    .body(EmployeeDTO.class);
        } catch (Exception e) {
            logger.error("Error in EmployeeRestClientImpl:: getEmployeeById :: {}", e.getLocalizedMessage());
            throw new RuntimeException(e);
        }
    }

    @Override
    public EmployeeDTO createEmployee(EmployeeDTO employeeDTO) {
        logger.trace("EmployeeRestClientImpl:: createEmployee :: employeeDTO: {}", employeeDTO);
        try {
            return restClient.post()
                    .uri("employees")
                    .body(employeeDTO)
                    .retrieve()
                    .onStatus(HttpStatusCode::is4xxClientError, (req, res) -> {
                        logger.debug("EmployeeRestClientImpl:: createEmployee ::Bad Request Error Occurred");
                        logger.error("EmployeeRestClientImpl:: createEmployee :: {}",
                                new String(res.getBody().readAllBytes()));
                        throw new RuntimeException("Resource not found");
                    })
                    .body(EmployeeDTO.class);
        } catch (Exception e) {
            logger.error("Error in EmployeeRestClientImpl:: createEmployee :: {}", e.getLocalizedMessage());
            throw new RuntimeException(e);
        }
    }
}
