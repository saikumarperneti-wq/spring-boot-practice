package com.codingshuttle.spring_boot_practice.spring_data_jpa.repository;

import com.codingshuttle.spring_boot_practice.spring_data_jpa.entity.Insurance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InsuranceRepository extends JpaRepository<Insurance, Long> {
}