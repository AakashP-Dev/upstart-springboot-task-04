package com.upstart.springboot_task04.dto;

public class EmployeeResponseDto {
	private int id;
	private String name;
	private String role;
	private String deptName;
	
	public EmployeeResponseDto(int id, String name, String role, String deptName) {
		this.id = id;
		this.name = name;
		this.role = role;
		this.deptName = deptName;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getRole() {
		return role;
	}

	public String getDeptName() {
		return deptName;
	}
}
