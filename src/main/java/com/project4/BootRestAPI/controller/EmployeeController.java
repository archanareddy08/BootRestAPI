package com.project4.BootRestAPI.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project4.BootRestAPI.model.Employee;
import com.project4.BootRestAPI.service.EmployeeService;

@RestController
@RequestMapping("/api/employee")
public class EmployeeController {
	
	@Autowired
	private EmployeeService eserv;

	public EmployeeController(EmployeeService eserv) {
		super();
		this.eserv = eserv;
	}
	@PostMapping()
	public ResponseEntity<Employee> saveEmployees(@RequestBody Employee emp){
		return new ResponseEntity<Employee>(eserv.saveEmployee(emp),HttpStatus.CREATED);
	}

}
