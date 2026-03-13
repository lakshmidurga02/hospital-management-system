package com.hospital.management.HMS.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.hospital.management.HMS.Entity.Doctor;
import com.hospital.management.HMS.Entity.Patient;
import com.hospital.management.HMS.Repository.DoctorRepository;
import com.hospital.management.HMS.exception.DoctorNotFoundException;

@Service
public class DoctorServiceImpl implements DoctorService{
	
	private final DoctorRepository doctorRepository;
	
	public DoctorServiceImpl(DoctorRepository doctorRepository) {
		  this.doctorRepository = doctorRepository;
	}

	@Override
	public Doctor addDoctor(Doctor doctor) {
		return doctorRepository.save(doctor);
	}

	@Override
	public List<Doctor> getAllDoctors() {
		return doctorRepository.findAll();
	}

	@Override
	public Optional<Doctor> getDoctorById(Long doctorId) {	
		return doctorRepository.findById(doctorId);
	}

	@Override
	public Doctor updateDoctor(Doctor doctor) {
		 if (doctor.getDoctorId() == null) {
		        return null;
		    }

		    if (doctorRepository.existsById(doctor.getDoctorId())) {
		        return doctorRepository.save(doctor);
		    }
		return null;
	}

	@Override
	public void deleteDoctorById(Long doctorId) {
		Doctor doctor = doctorRepository.findById(doctorId)
	            .orElseThrow(() ->
	                new DoctorNotFoundException("Doctor not found with id: " + doctorId)
	            );

	    doctorRepository.delete(doctor);
	}

	@Override
	public Optional<Doctor> getDoctorByEmail(String email) {
		return doctorRepository.findByEmail(email);
	}

	@Override
	public List<Patient> getPatientsByDoctorId(Long doctorId) {
		Optional<Doctor> doctor = doctorRepository.findById(doctorId);

	    if (doctor.isPresent()) {
	        return doctor.get().getPatients();
	    }
	    return List.of();
	}

}
