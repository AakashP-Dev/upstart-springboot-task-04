package com.upstart.springboot_task04.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.upstart.springboot_task04.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Integer> {
	Department findByDeptName(String deptName);
}