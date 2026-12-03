package com.codingshuttle.spring_boot_practice.spring_data_jpa.repository;

import com.codingshuttle.spring_boot_practice.spring_data_jpa.dto.BloodGroupStats;
import com.codingshuttle.spring_boot_practice.spring_data_jpa.dto.CPatientInfo;
import com.codingshuttle.spring_boot_practice.spring_data_jpa.dto.IPatientInfo;
import com.codingshuttle.spring_boot_practice.spring_data_jpa.entity.Patient;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

    @Query("select p.id as id, p.name as name, p.email as email from Patient p")
    List<IPatientInfo> getPatientInfo();

    @Query("select new com.codingshuttle.spring_boot_practice.spring_data_jpa.dto.CPatientInfo(p.id, p.name) " +
            "from Patient p")
    List<CPatientInfo> getPatientInfoConcrete();

    @Query("select new com.codingshuttle.spring_boot_practice.spring_data_jpa.dto.BloodGroupStats(p.bloodGroup, " +
            "COUNT(p)) from Patient p group by p.bloodGroup order by COUNT(p) desc")
    List<BloodGroupStats> getBloodGroupStats();

    @Modifying
    @Transactional
    @Query("update Patient p set p.name=:name where p.id=:id")
    int updatePatientName(@Param("name") String name, @Param("id") Long id);

    @Query("select p from Patient p LEFT JOIN FETCH p.appointments")
    List<Patient> getAllPatientsInfo();
}
