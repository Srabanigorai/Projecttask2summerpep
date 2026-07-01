package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Employee;
import com.example.demo.service.EmployeeService;

@RestController
public class EmployeeController {

    @Autowired
    EmployeeService service;

    @PostMapping("/create")
    public Employee create(@RequestBody Employee e){

        return service.save(e);
    }

    @GetMapping("/display")
    public List<Employee> display(){

        return service.display();
    }

    @PutMapping("/raise/{id}/{amount}")
    public Employee raise(@PathVariable int id,
                          @PathVariable double amount){

        return service.raiseSalary(id, amount);
    }

}