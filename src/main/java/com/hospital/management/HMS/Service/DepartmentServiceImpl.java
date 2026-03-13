package com.hospital.management.HMS.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.hospital.management.HMS.Entity.Department;
import com.hospital.management.HMS.Entity.Doctor;
import com.hospital.management.HMS.Repository.DepartmentRepository;
import com.hospital.management.HMS.exception.ResourceNotFoundException;

@Service
public class DepartmentServiceImpl implements DepartmentService {

	private final DepartmentRepository departmentRepository;
	
	public DepartmentServiceImpl(DepartmentRepository departmentRepository) {
		 this.departmentRepository = departmentRepository;
	}

	@Override
	public Department addDepartment(Department department) {
        return departmentRepository.save(department);
	}

	@Override
	public List<Department> getAllDepartments() {
	    return departmentRepository.findAll();
	}

	@Override
	public Department getDepartmentById(Long departmentId) {
	    return departmentRepository.findById(departmentId)
	            .orElseThrow(() ->
	                new ResourceNotFoundException("Department not found with id: " + departmentId)
	            );
	}

	@Override
	public void deleteDepartmentById(Long departmentId) {
		Optional<Department> department = departmentRepository.findById(departmentId);
	    if (department.isPresent()) {
	        departmentRepository.delete(department.get());
	    }	
	}

	@Override
	public List<Doctor> getDoctorsBydepartmentId(Long departmentId) {
		Optional<Department> department =
	            departmentRepository.findById(departmentId);
		
	    if (department.isPresent()) {
	        return department.get().getDoctors();
	    }
	    return List.of();
	}

}
