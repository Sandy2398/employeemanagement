package com.example.employee_management.service;

import java.util.List;

import org.bson.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;

import com.example.employee_management.repository.EmployeeRepository;

@Service
public class Employeeservice {

    @Autowired
    private EmployeeRepository repository;

    
    public Employee saveEmployee(Employee employee) {
        return repository.saveAll(employee);
    }

   
    public List<Document> getAllEmployees() {
        return repository.findAll();
    }

    
    public Document getEmployeeById(@NonNull String employeeId) {
        return repository.findById(employeeId).orElse(null);
    }

   
    public Document updateEmployee(String employeeId, Employee employee) {

        Document existingEmployee = repository.findById(employeeId).orElse(null);

        if (existingEmployee != null) {
            existingEmployee.put("employeeName", employee.getEmployeeName());
            existingEmployee.put("employeeEmail", employee.getEmployeeEmail());
            existingEmployee.put("location", employee.getLocation());

            return repository.save(existingEmployee);
        }

        return null;
    }

  
    public String deleteEmployee(@NonNull String employeeId) {

        repository.deleteById(employeeId);

        return "Employee Deleted Successfully";
    }
}