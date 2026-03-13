package com.hospital.management.HMS.Service;

import java.util.List;
import java.util.Optional;

import com.hospital.management.HMS.Entity.Doctor;
import com.hospital.management.HMS.Entity.Patient;

public interface DoctorService {
	
	Doctor addDoctor (Doctor doctor);
	
	List<Doctor> getAllDoctors();
	
	Optional<Doctor> getDoctorById(Long doctorId);
	
	Doctor updateDoctor(Doctor doctor);
	
	void deleteDoctorById(Long doctorId);
	
	List<Patient> getPatientsByDoctorId(Long doctorId);
	
	Optional<Doctor> getDoctorByEmail(String email);
	

}
