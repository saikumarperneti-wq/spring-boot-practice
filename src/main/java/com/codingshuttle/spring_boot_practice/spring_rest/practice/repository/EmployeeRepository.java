package com.codingshuttle.spring_boot_practice.spring_rest.practice.repository;

import com.codingshuttle.spring_boot_practice.spring_rest.practice.entity.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<EmployeeEntity, Long> {
}
