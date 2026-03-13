package com.hospital.management.HMS.Service;

import java.util.List;
import java.util.Optional;

import com.hospital.management.HMS.Entity.Patient;

public interface PatientService {

	Patient addPatient (Patient patient);
	
	String deletePatientById (Long patientID);
	
	List<Patient> getAllPatients();
	
	List<Patient> getPatientsByGender(String gender);

	List<Patient> getPatientsByDoctorId(Long doctorId);
	
	Optional<Patient> getPatientById(Long patientId);
	
	List<Patient> getPatientsByAge(int age);
	
	
}
