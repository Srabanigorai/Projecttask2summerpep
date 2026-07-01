package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Employee;
import com.example.demo.repository.EmployeeRepository;

@Service
public class EmployeeService {

    @Autowired
    EmployeeRepository repo;

    public Employee save(Employee e) {

        if(e.getDesignation().equalsIgnoreCase("Programmer"))
            e.setSalary(25000);

        else if(e.getDesignation().equalsIgnoreCase("Manager"))
            e.setSalary(300000);

        else if(e.getDesignation().equalsIgnoreCase("Tester"))
            e.setSalary(20000);

        return repo.save(e);
    }

    public List<Employee> display(){

        return repo.findAll();
    }

    public Employee raiseSalary(int id,double amount){

        Employee emp=repo.findById(id).get();

        emp.setSalary(emp.getSalary()+amount);

        return repo.save(emp);

    }

}