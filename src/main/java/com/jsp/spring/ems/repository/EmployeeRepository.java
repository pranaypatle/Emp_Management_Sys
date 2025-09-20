package com.jsp.spring.ems.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.jsp.spring.ems.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
//JPQL
	@Query("FROM Employee e WHERE e.title=?1")
	List<Employee> fetchBytitle(String title);

	List<Employee> findBetweenSalary(int salary1, int salary2);



	 

}
