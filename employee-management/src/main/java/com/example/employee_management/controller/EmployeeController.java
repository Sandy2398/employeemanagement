package com.example.employee_management.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.employee_management.service.Employee;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService service;

   
    @PostMapping
    public Employee createEmployee(@RequestBody Employee employee) {
        return service.saveEmployee(employee);
    }

   
    @GetMapping("/displayAll")
    public List<Employee> getAllEmployees() {
        return service.getAllEmployees();
    }

    
    @GetMapping("/display/{employeeId}")
    public Employee getEmployeeById(@PathVariable String employeeId) {
        return service.getEmployeeById(employeeId);
    }

   
    @PutMapping("/update/{employeeId}")
    public Employee updateEmployee(@PathVariable String employeeId,
                                   @RequestBody Employee employee) {
        return service.updateEmployee(employeeId, employee);
    }

    
    @DeleteMapping("/delete/{employeeId}")
    public String deleteEmployee(@PathVariable String employeeId) {
        return service.deleteEmployee(employeeId);
    }
}