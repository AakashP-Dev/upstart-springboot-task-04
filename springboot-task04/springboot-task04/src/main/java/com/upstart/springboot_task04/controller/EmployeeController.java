package com.upstart.springboot_task04.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.upstart.springboot_task04.dto.EmployeeRequestDto;
import com.upstart.springboot_task04.dto.EmployeeResponseDto;
import com.upstart.springboot_task04.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
public class EmployeeController {
	private final EmployeeService employeeService;

	public EmployeeController(EmployeeService employeeService) {
		this.employeeService = employeeService;
	}
	
	@PostMapping("/employees")
	public EmployeeResponseDto saveEmployeeDetails(@Valid @RequestBody EmployeeRequestDto request) {
		return employeeService.saveEmployee(request);
	}
	
	@GetMapping("/employees")
	public List<EmployeeResponseDto> getAllEmployeeDetails(){
		return employeeService.getAllEmployees();
	}
	
	@GetMapping("/health")
	public String healthCheck() {
	    return "Task 04 Secured API is up and running!";
	}
}
