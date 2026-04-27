package com.ems.service;

import java.util.List;

import com.ems.entity.Employee;

public interface EmployeeServices {
	
	List<Employee> getAllEmployees();
	
	Employee saveEmployee(Employee employee);

	Employee getEmployeeById(Long id);
	
	void deleteEmployeeById(Long id);
}
