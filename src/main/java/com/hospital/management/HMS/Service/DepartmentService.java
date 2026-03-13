package com.hospital.management.HMS.Service;

import java.util.List;


import com.hospital.management.HMS.Entity.Department;
import com.hospital.management.HMS.Entity.Doctor;

public interface DepartmentService {
	
	Department addDepartment(Department department);
	
	List<Department> getAllDepartments();
	
	Department getDepartmentById(Long departmentId);
	
	void deleteDepartmentById(Long departmentId);
	
	List<Doctor> getDoctorsBydepartmentId(Long departmentId);

}
