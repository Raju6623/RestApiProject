package com.sathya.restapi.employee.services;

import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import com.sathya.restapi.employee.model.Employee;
import com.sathya.restapi.employee.repository.EmployeeRepository;
@Service
public class EmployeeService {

	@Autowired
	EmployeeRepository employeeRepository;
	
	public  Employee saveAllEmployeeData(Employee employee)
	{
		return  employeeRepository.save(employee);
		
	}

}
