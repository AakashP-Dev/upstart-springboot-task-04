package com.upstart.sprintboot_task04.service_test;

import com.upstart.springboot_task04.dto.EmployeeRequestDto;
import com.upstart.springboot_task04.dto.EmployeeResponseDto;
import com.upstart.springboot_task04.entity.Department;
import com.upstart.springboot_task04.entity.Employee;
import com.upstart.springboot_task04.repository.DepartmentRepository;
import com.upstart.springboot_task04.repository.EmployeeRepository;
import com.upstart.springboot_task04.service.EmployeeService;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @Mock
    private DepartmentRepository departmentRepository;

    @InjectMocks
    private EmployeeService employeeService;

    @Test
    public void testSaveEmployee_WhenDepartmentIsNew() {
        // 1. Arrange
        EmployeeRequestDto request = new EmployeeRequestDto();
        request.setDept_name("Aakash");
        request.setRole("Backend Developer");
        request.setDept_name("Engineering");

        Department savedDept = new Department("Engineering");
        Employee savedEmp = new Employee("Aakash", "Backend Developer", savedDept);

        Mockito.when(departmentRepository.findByDeptName("Engineering")).thenReturn(null);
        Mockito.when(departmentRepository.save(Mockito.any(Department.class))).thenReturn(savedDept);
        Mockito.when(employeeRepository.save(Mockito.any(Employee.class))).thenReturn(savedEmp);

        // 2. Act
        EmployeeResponseDto response = employeeService.saveEmployee(request);

        // 3. Assert
        Assertions.assertEquals("Aakash", response.getName());
        Assertions.assertEquals("Backend Developer", response.getRole());
        Assertions.assertEquals("Engineering", response.getDeptName());
    }

    @Test
    public void testSaveEmployee_WhenDepartmentAlreadyExists() {
        // 1. Arrange
        EmployeeRequestDto request = new EmployeeRequestDto();
        request.setEmp_name("Anbarasu");
        request.setRole("FinTech Analyst");
        request.setDept_name("Finance");

        Department existingDept = new Department("Finance");
        Employee savedEmp = new Employee("Anbarasu", "FinTech Analyst", existingDept);

        Mockito.when(departmentRepository.findByDeptName("Finance")).thenReturn(existingDept);
        Mockito.when(employeeRepository.save(Mockito.any(Employee.class))).thenReturn(savedEmp);

        // 2. Act
        EmployeeResponseDto response = employeeService.saveEmployee(request);

        // 3. Assert
        Assertions.assertEquals("Anbarasu", response.getName());
        Assertions.assertEquals("Finance", response.getDeptName());
        // Verify departmentRepository.save() was NEVER called since Finance already existed
        Mockito.verify(departmentRepository, Mockito.never()).save(Mockito.any(Department.class));
    }

    @Test
    public void testGetAllEmployees() {
        // 1. Arrange
        Department dept = new Department("IT");
        List<Employee> fakeList = new ArrayList<>();
        fakeList.add(new Employee("Rahul", "Tester", dept));

        Mockito.when(employeeRepository.findAll()).thenReturn(fakeList);

        // 2. Act
        List<EmployeeResponseDto> result = employeeService.getAllEmployees();

        // 3. Assert
        Assertions.assertEquals(1, result.size());
        Assertions.assertEquals("Rahul", result.get(0).getName());
        Assertions.assertEquals("IT", result.get(0).getDeptName());
    }
}
