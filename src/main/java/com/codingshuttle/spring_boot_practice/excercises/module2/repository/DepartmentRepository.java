package com.codingshuttle.spring_boot_practice.excercises.module2.repository;

import com.codingshuttle.spring_boot_practice.excercises.module2.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {
}
