package com.upstart.springboot_task04.dto;

import jakarta.validation.constraints.NotBlank;

public class EmployeeRequestDto {
	@NotBlank(message = "Name cannot be blank")
	private String empName;
	
	@NotBlank(message = "Role cannot be Blank")
	private String role;
	
	@NotBlank(message = "Department Name cannot be blank")
	private String deptName;

	public EmployeeRequestDto() {
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmp_name(String empName) {
		this.empName = empName;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public String getDeptName() {
		return deptName;
	}

	public void setDept_name(String deptName) {
		this.deptName = deptName;
	}
}
