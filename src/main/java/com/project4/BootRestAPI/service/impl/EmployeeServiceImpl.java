package com.project4.BootRestAPI.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project4.BootRestAPI.model.Employee;
import com.project4.BootRestAPI.repository.EmployeeRepository;
import com.project4.BootRestAPI.service.EmployeeService;
@Service
public class EmployeeServiceImpl implements EmployeeService {
	@Autowired
	private EmployeeRepository erepo;
	
	public EmployeeServiceImpl(EmployeeRepository erepo) {
		super();
		this.erepo = erepo;
	}
	
	@Override
	public Employee saveEmployee(Employee emp) {
		return erepo.save(emp);
	}
	@Override
	public List<Employee> getAllEmployee() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Employee getEmployeeById(Long id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Employee updateEmployee(Employee emp, Long id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void deleteEmployee(Long id) {
		// TODO Auto-generated method stub

	}

}