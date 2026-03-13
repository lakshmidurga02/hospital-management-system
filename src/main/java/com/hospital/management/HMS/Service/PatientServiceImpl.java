package com.hospital.management.HMS.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.hospital.management.HMS.Entity.Doctor;
import com.hospital.management.HMS.Entity.Patient;
import com.hospital.management.HMS.Repository.DoctorRepository;
import com.hospital.management.HMS.Repository.PatientRepository;
import com.hospital.management.HMS.exception.DoctorNotFoundException;

@Service
public class PatientServiceImpl implements PatientService{
	
	 private final PatientRepository patientRepository;
	    private final DoctorRepository doctorRepository;

	    public PatientServiceImpl(PatientRepository patientRepository,
	                              DoctorRepository doctorRepository) {
	        this.patientRepository = patientRepository;
	        this.doctorRepository = doctorRepository;
	}

	@Override
	public Patient addPatient(Patient patient) {
		return patientRepository.save(patient);
	}

	@Override
	public String deletePatientById(Long patientID) {
		if (patientRepository.existsById(patientID)) {
            patientRepository.deleteById(patientID);
            return "Patient deleted successfully";
        }
        return "Patient not found";
	}

	@Override
	public List<Patient> getAllPatients() {
		return patientRepository.findAll();
	}

	@Override
	public List<Patient> getPatientsByGender(String gender) {
		List<Patient> allPatients = patientRepository.findAll();
	    List<Patient> result = new ArrayList<>();

	    for (Patient patient : allPatients) {
	        if (patient.getGender() != null &&
	            patient.getGender().equalsIgnoreCase(gender)) {
	            result.add(patient);
	        }
	    }
	    return result;
	}

	@Override
	public List<Patient> getPatientsByDoctorId(Long doctorId) {
		 Doctor doctor = doctorRepository.findById(doctorId)
		            .orElseThrow(() ->
		                new DoctorNotFoundException("Doctor not found with id: " + doctorId)
		            );

		    return doctor.getPatients();
	}

	@Override
	public Optional<Patient> getPatientById(Long patientId) {
		return patientRepository.findById(patientId);
	}

	@Override
	public List<Patient> getPatientsByAge(int age) {
		 List<Patient> allPatients = patientRepository.findAll();
		    List<Patient> result = new ArrayList<>();

		    for (Patient patient : allPatients) {
		        if (patient.getAge() == age) {
		            result.add(patient);
		        }
		    }
		    return result;
	}

}
