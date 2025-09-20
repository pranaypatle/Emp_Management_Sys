package com.jsp.spring.ems.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.spring.ems.entity.Employee;
import com.jsp.spring.ems.exception.EmployeeDataNotFoundException;
import com.jsp.spring.ems.exception.EmployeeNotFoundByIdException;
import com.jsp.spring.ems.exception.EmployeeNotFoundBytitle;
import com.jsp.spring.ems.exception.EmployessSalaryBetweenNotFound;
import com.jsp.spring.ems.repository.EmployeeRepository;
import com.jsp.spring.ems.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService {
	@Autowired
	private EmployeeRepository repository;

	@Override
	public Employee addEmployee(Employee employee) {
		return repository.save(employee);
	
	}

	@Override
	public List<Employee> findAllEmployee() {
		List<Employee> emp2=repository.findAll();
		if(emp2.isEmpty()) {
		throw new EmployeeDataNotFoundException("Failed to find the all Employee object");
	}
		else {
			return emp2;
		}
}


	@Override
	public Employee findByEmployeeId(int id) {
		Optional<Employee> optional=repository.findById(id);
		
		if(optional.isEmpty()) {
		throw new EmployeeNotFoundByIdException("Failed to find the employee object");
	
	}else {
		Employee employee= optional.get();
		return employee;
	}
	}

	@Override
	public Employee updateById(int id, Employee updatedEmployee) {
		Optional<Employee> optional=repository.findById(id);
		
		if(optional.isEmpty()) {
//			throw new EmployeeNotFoundByIdException("Failed to find the employee object");	
			return null;
		}
		else {
			Employee existingEmployee = optional.get();
			updatedEmployee.setId(existingEmployee.getId());
			return repository.save(updatedEmployee);
		}
		
	}

	@Override
	public Employee deleteById(int id) {
		Optional<Employee> optional=repository.findById(id);
		if(optional.isEmpty()) {
//			throw new EmployeeNotFoundByIdException("Failed to find the employee object");
			return null;
	}
		else {
			Employee employee=optional.get();
			repository.delete(employee);
			return employee;
		}
		
}

	@Override
	public List<Employee> fetchByEmployeeTitle(String title) {
		List<Employee> employees=repository.fetchBytitle(title);
		if(employees.isEmpty()) {
		 throw new EmployeeNotFoundBytitle("failed to find the employee object");
	}
		else {
			return employees;
		}
	}

	@Override
	public List<Employee> fetchBySalaryBetween(int salary1, int salary2) {
		List<Employee> employees=repository.findBetweenSalary(salary1,salary2);
		if(employees.isEmpty()) {
			throw new EmployessSalaryBetweenNotFound("failed to find the salary betwwen");
		}
		else {
			return employees;
		}
	}

//	@Override
//	public List<Employee> deleteAll(Employee employee) {
//		List<Employee> emp2=repository.deleteAll(employee);
//		if(emp2.isEmpty()) {
//		return null;
//	}
//		else {
//			return emp2;
//		}
//}
		
	}

