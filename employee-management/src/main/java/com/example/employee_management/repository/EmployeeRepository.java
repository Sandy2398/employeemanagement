package com.example.employee_management.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.employee_management.service.Employee;

import org.bson.Document;

@Repository
public interface EmployeeRepository extends MongoRepository<Document, String> {

    Employee saveAll(Employee employee);

}