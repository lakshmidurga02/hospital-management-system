package com.hospital.management.HMS.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospital.management.HMS.Entity.Department;
import com.hospital.management.HMS.Entity.Doctor;
import com.hospital.management.HMS.Service.DepartmentService;

@RestController
@RequestMapping("/departments")
public class DepartmentController {
	
	private final DepartmentService departmentService;
	
	public DepartmentController(DepartmentService departmentService) {
		 this.departmentService = departmentService;	 
	}
	 @PostMapping
	    public Department addDepartment(@RequestBody Department department) {
	        return departmentService.addDepartment(department);
	    }

	    @GetMapping
	    public List<Department> getAllDepartments() {
	        return departmentService.getAllDepartments();
	    }

	    @GetMapping("/{id}")
	    public Department getDepartmentById(@PathVariable Long id) {
	        return departmentService.getDepartmentById(id);
	    }

	    @DeleteMapping("/{id}")
	    public String deleteDepartment(@PathVariable Long id) {
	        departmentService.deleteDepartmentById(id);
	        return "Department deleted successfully";
	    }

	    @GetMapping("/{id}/doctors")
	    public List<Doctor> getDoctorsBydepartment(@PathVariable Long id) {
	        return departmentService.getDoctorsBydepartmentId(id);
	    }
}
