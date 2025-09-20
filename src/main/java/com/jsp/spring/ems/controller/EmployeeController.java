package com.jsp.spring.ems.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.spring.ems.entity.Employee;
import com.jsp.spring.ems.service.EmployeeService;
import com.jsp.spring.ems.serviceImpl.EmployeeServiceImpl;
import com.jsp.spring.ems.utility.ResponseStructure;

//@Controller
//@ResponseBody
@RestController
@RequestMapping("/employees")
public class EmployeeController {
	@Autowired
	private EmployeeService service;
//EmployeeService employeeService  =new EmployeeServiceImpl(); <---- internally hapning upcasting

//	@RequestMapping(value = "/add-employee", method = RequestMethod.POST)
	@PostMapping
	public ResponseEntity<ResponseStructure<Employee>> addEmployee(@RequestBody Employee employee) {
		Employee employee2 = service.addEmployee(employee);

		ResponseStructure<Employee> rs = new ResponseStructure<Employee>();
		rs.setStatusCode(HttpStatus.CREATED.value());
		rs.setMessage("Employee object created succesfully");
		rs.setData(employee2);
		return new ResponseEntity<ResponseStructure<Employee>>(rs, HttpStatus.CREATED);
	}

//	@RequestMapping(value = "/find-all", method = RequestMethod.GET)
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Employee>>> findAllEmployee() {
		List<Employee> employees = service.findAllEmployee();

		ResponseStructure<List<Employee>> rs = new ResponseStructure<List<Employee>>();
		rs.setStatusCode(HttpStatus.FOUND.value());
		rs.setMessage("Employee object found succesfully");
		rs.setData(employees);
		return new ResponseEntity<ResponseStructure<List<Employee>>>(rs, HttpStatus.CREATED);
	}

//	@RequestMapping(value = "/find-by-id", method = RequestMethod.GET)
	@GetMapping("/id")
	public ResponseEntity<ResponseStructure<Employee>> findByEmployeeId(int id) {
		Employee employee2 = service.findByEmployeeId(id);

		ResponseStructure<Employee> rs = new ResponseStructure<Employee>();
		rs.setStatusCode(HttpStatus.FOUND.value());
		rs.setMessage("Employee object found by id succesfully");
		rs.setData(employee2);
		return new ResponseEntity<ResponseStructure<Employee>>(rs, HttpStatus.CREATED);
	}

//	@RequestMapping(value = "/update-by-id", method = RequestMethod.PUT)
	@PutMapping
	public ResponseEntity<ResponseStructure<Employee>> updateByEmployeeId(int id,
			@RequestBody Employee updatedEmployee) {
		Employee employee2 = service.updateById(id, updatedEmployee);
		ResponseStructure<Employee> rs = new ResponseStructure<Employee>();
		rs.setStatusCode(HttpStatus.OK.value());
		rs.setMessage("Employee object update by id succesfully");
		rs.setData(employee2);
		return new ResponseEntity<ResponseStructure<Employee>>(rs, HttpStatus.CREATED);
	}

//	@RequestMapping(value = "/delete-by-id", method = RequestMethod.DELETE)
	@DeleteMapping
	public ResponseEntity<ResponseStructure<Employee>> deleteByEmployeeId(int id) {
		Employee employee2 = service.deleteById(id);
		ResponseStructure<Employee> rs = new ResponseStructure<Employee>();
		rs.setStatusCode(HttpStatus.OK.value());
		rs.setMessage("Employee object Deleted by id succesfully");
		rs.setData(employee2);
		return new ResponseEntity<ResponseStructure<Employee>>(rs, HttpStatus.CREATED);
	}
	@GetMapping("/title")
public ResponseEntity<ResponseStructure<List<Employee>>> fetchByEmployeeTitle(String title){
	List<Employee> employees = service.fetchByEmployeeTitle(title);

	ResponseStructure<List<Employee>> rs = new ResponseStructure<List<Employee>>();
	rs.setStatusCode(HttpStatus.FOUND.value());
	rs.setMessage("Employee object found succesfully");
	rs.setData(employees);
	return new ResponseEntity<ResponseStructure<List<Employee>>>(rs, HttpStatus.CREATED);
}
	@GetMapping("/salary")
	public ResponseEntity<ResponseStructure<List<Employee>>> fetchBySalaryBetween(int salary1, int salary2){
		List<Employee> employees = service.fetchBySalaryBetween(salary1,salary2);
		ResponseStructure<List<Employee>> rs = new ResponseStructure<List<Employee>>();
		rs.setStatusCode(HttpStatus.FOUND.value());
		rs.setMessage("Employee object found succesfully");
		rs.setData(employees);
		return new ResponseEntity<ResponseStructure<List<Employee>>>(rs, HttpStatus.CREATED);
	}
}
