package com.akash.employee_management.controller;

import com.akash.employee_management.entity.Employee;
import com.akash.employee_management.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Sort;

import java.util.List;

@RestController  // it tell spring that this class handle apis
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeRepository employeeRepository;

    // postmapping help to add employees in database
    @PostMapping
    public Employee addEmployee(@RequestBody Employee employee) {
        return employeeRepository.save(employee);
    }

    // Get all employees        now check in postman
    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }



    @DeleteMapping("/{id}")    // now we can delete also from data base like
    public String deleteEmployee(@PathVariable Long id) {

        employeeRepository.deleteById(id);

        return "Employee deleted successfully";
    }


    @PutMapping("/{id}")
    public Employee updateEmployee(@PathVariable Long id,
                                   @RequestBody Employee updatedEmployee) {

        Employee employee = employeeRepository.findById(id).orElse(null);

        if (employee != null) {

            employee.setName(updatedEmployee.getName());
            employee.setDepartment(updatedEmployee.getDepartment());

            return employeeRepository.save(employee);
        }

        return null;
    }


    @GetMapping("/name/{name}")
    public List<Employee> getEmployeesByName(@PathVariable String name) {

        return employeeRepository.findByName(name);
    }

    @GetMapping("/sortByName")   // we can sort data by name
    public List<Employee> sortEmployeesByName() {

        return employeeRepository.findAll(Sort.by(Sort.Direction.ASC, "name")); //
    }

    @GetMapping("/sortById") // by id also like
    public List<Employee> sortEmployeesById() {

        return employeeRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
    }




}