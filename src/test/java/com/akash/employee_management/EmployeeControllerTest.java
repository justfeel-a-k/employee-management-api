package com.akash.employee_management;

import com.akash.employee_management.controller.EmployeeController;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import com.akash.employee_management.entity.Employee;

public class EmployeeControllerTest {

    @Test
    public void testController() {

        EmployeeController controller = new EmployeeController();

        assertNotNull(controller);
    }

    @Test
    public void testEmployeeData() {

        Employee employee = new Employee();

        employee.setName("Akash");
        employee.setDepartment("Cyber");

        assertNotNull(employee.getName());
        assertNotNull(employee.getDepartment());
    }



}