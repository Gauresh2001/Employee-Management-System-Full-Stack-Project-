package com.ems.service.imp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ems.entity.Employee;
import com.ems.repository.EmployeeRepository;
import com.ems.service.EmployeeServices;

import lombok.extern.slf4j.Slf4j;



@Slf4j
@Service
public class EmployeeServicesImpl implements EmployeeServices {

	@Autowired
	private EmployeeRepository Repository;
	
	@Override
	public List<Employee> getAllEmployees() {
		
		
		return Repository.findAll();
	}
	
	@Override
	public Employee saveEmployee(Employee employee) {
		return Repository.save(employee);
	}
	
	@Override
	public Employee getEmployeeById(Long id)
	{
		return Repository.findById(id).orElseThrow();
	}
	
	@Override
	public void deleteEmployeeById(Long id) {
		Repository.deleteById(id);
	}
	
	
}
