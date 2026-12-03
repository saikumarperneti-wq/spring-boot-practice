package com.codingshuttle.spring_boot_practice.excercises.module2.repository;

import com.codingshuttle.spring_boot_practice.excercises.module2.entity.Departments;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentsRepository extends JpaRepository<Departments, Long> {
}
