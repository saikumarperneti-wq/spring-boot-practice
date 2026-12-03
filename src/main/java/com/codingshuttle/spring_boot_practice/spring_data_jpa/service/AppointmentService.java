package com.codingshuttle.spring_boot_practice.spring_data_jpa.service;

import com.codingshuttle.spring_boot_practice.spring_data_jpa.entity.Appointment;
import com.codingshuttle.spring_boot_practice.spring_data_jpa.entity.Doctor;
import com.codingshuttle.spring_boot_practice.spring_data_jpa.entity.Patient;
import com.codingshuttle.spring_boot_practice.spring_data_jpa.repository.AppointmentRepository;
import com.codingshuttle.spring_boot_practice.spring_data_jpa.repository.DoctorRepository;
import com.codingshuttle.spring_boot_practice.spring_data_jpa.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;

    @Transactional
    public void createAppointment(Appointment appointment) {
        appointmentRepository.save(appointment);
    }

    @Transactional
    public void deleteAppointment(long id) {

        Appointment appointment = appointmentRepository.findById(id).orElseThrow();
        Patient patient = appointment.getPatient();
        Doctor doctor = appointment.getDoctor();

        if(patient != null) {
            patient.getAppointments().removeIf(
                    appointment1 -> Objects.equals(appointment1.getId(), appointment.getId())
            );
        }

        if(doctor != null) {
            doctor.getAppointments().removeIf(
                    appointment1 -> Objects.equals(appointment1.getId(), appointment.getId())
            );
        }

        appointmentRepository.deleteById(id);
    }
}
