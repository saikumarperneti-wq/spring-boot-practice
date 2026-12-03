package com.codingshuttle.spring_boot_practice;

import com.codingshuttle.spring_boot_practice.spring_data_jpa.entity.Appointment;
import com.codingshuttle.spring_boot_practice.spring_data_jpa.entity.Doctor;
import com.codingshuttle.spring_boot_practice.spring_data_jpa.entity.Patient;
import com.codingshuttle.spring_boot_practice.spring_data_jpa.repository.DoctorRepository;
import com.codingshuttle.spring_boot_practice.spring_data_jpa.repository.PatientRepository;
import com.codingshuttle.spring_boot_practice.spring_data_jpa.service.AppointmentService;
import com.codingshuttle.spring_boot_practice.spring_data_jpa.service.DoctorService;
import com.codingshuttle.spring_boot_practice.spring_data_jpa.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;

@SpringBootTest
public class AppointmentServiceTest {

    @Autowired
    DoctorRepository doctorRepository;

    @Autowired
    PatientRepository patientRepository;

    @Autowired
    AppointmentService appointmentService;

    @Autowired
    PatientService patientService;

    @Autowired
    DoctorService doctorService;

    @Test
    void testCreateAppointment(){

        Doctor doctor = doctorRepository.findById(1L).orElseThrow();
        Patient patient = patientRepository.findById(1L).orElseThrow();

        Appointment appointment = Appointment.builder()
                .appointmentTime(LocalDateTime.of(2026, 12, 04, 12, 0, 0))
                .status("Booked")
                .doctor(doctor)
                .patient(patient)
                .reason("Fever")
                .build();

        appointmentService.createAppointment(appointment);
    }

    @Test
    void testDeleteAppointment(){
        appointmentService.deleteAppointment(1L);
    }
}
