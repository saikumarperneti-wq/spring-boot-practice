package com.codingshuttle.spring_boot_practice.spring_data_jpa.repository;

import com.codingshuttle.spring_boot_practice.spring_data_jpa.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}