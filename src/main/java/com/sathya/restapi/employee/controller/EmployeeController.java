package com.sathya.restapi.employee.controller;

import org.apache.catalina.connector.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sathya.restapi.employee.model.Employee;
import com.sathya.restapi.employee.services.EmployeeService;

import jakarta.persistence.Entity;
@RestController
@RequestMapping("/api/employee")
public class EmployeeController {

@Autowired

EmployeeService employeeService ;
@PostMapping("/save")

public ResponseEntity<Employee> saveEmployeeData (@RequestBody Employee employee)
{
Employee SaveEmp = 	employeeService.saveAllEmployeeData(employee);

return ResponseEntity.status(HttpStatus.CREATED)
									.header("info", "Employee Data Saved")
									.body(SaveEmp);

}










	
	
	
	
	
	

}
