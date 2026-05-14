package com.akash.employee_management;

import com.akash.employee_management.entity.Employee;
import com.akash.employee_management.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class EmployeeManagementApplicationTests {

	@Autowired
	private EmployeeRepository employeeRepository;

	@Test
	void testSaveEmployee() {

		Employee employee = new Employee();

		employee.setName("Akash");
		employee.setDepartment("Cyber Security");

		Employee savedEmployee = employeeRepository.save(employee);

		assertNotNull(savedEmployee.getId());
	}
}