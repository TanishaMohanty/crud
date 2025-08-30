package com.crud.springboot;

import java.util.List;

public interface EmployeeService {
	Employee createEmployee(Employee employee);
	List<Employee> readEmployees();
	boolean deleteEmployee(Long id);
	String updateEmployee(Long id,Employee employee);
	List<Employee> createEmployeeList(List<Employee> employee);
	

}
