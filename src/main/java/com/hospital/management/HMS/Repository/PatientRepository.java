package com.hospital.management.HMS.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hospital.management.HMS.Entity.Patient;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long>{

}
