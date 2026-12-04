package com.codingshuttle.spring_boot_practice.excercises.module3.repository;

import com.codingshuttle.spring_boot_practice.excercises.module3.entity.AdmissionRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdmissionRecordRepository extends JpaRepository<AdmissionRecord, Long> {
}