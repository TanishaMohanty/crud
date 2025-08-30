package com.crud.springboot;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class EmpController {
	EmployeeService employeeService = new EmployeeServicesImpl();
//	@Autowired
//	
//	EmployeeService employeeService; //Dependency Injection

	@GetMapping("/employees")
	public List<Employee> getAllEmployees() {

		return employeeService.readEmployees();
	}

	@PostMapping("/employees")
	public Employee createEmployee(@RequestBody Employee employee) {
		// employees.add(employee);
		return employeeService.createEmployee(employee);

	}

	@PostMapping("/employeeslist")
	public List<Employee> createEmployeeList(@RequestBody List<Employee> employee) {
		// employees.add(employee);
		return employeeService.createEmployeeList(employee);

	}

	@DeleteMapping("employees/{id}")
	public String deleteEmployee(@PathVariable Long id) {
		if (employeeService.deleteEmployee(id))
			return "Delete Successfully";
		return "Not found";
	}

}
