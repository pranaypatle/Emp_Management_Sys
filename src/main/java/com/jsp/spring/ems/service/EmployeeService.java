package com.jsp.spring.ems.service;

import java.util.List;

import com.jsp.spring.ems.entity.Employee;

public interface EmployeeService {

	Employee addEmployee(Employee employee);

	List<Employee> findAllEmployee();

	Employee findByEmployeeId(int id);

	Employee updateById(int id, Employee updatedEmployee);

	Employee deleteById(int id);

	List<Employee> fetchByEmployeeTitle(String title);

	List<Employee> fetchBySalaryBetween(int salary1, int salary2);

//	List<Employee> deleteAll(Employee employee);

}
