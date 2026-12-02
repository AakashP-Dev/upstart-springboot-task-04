package com.upstart.springboot_task04.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.upstart.springboot_task04.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
}
