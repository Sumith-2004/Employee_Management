package com.sumith.demo.controller;

import com.sumith.demo.entity.Employee;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import com.sumith.demo.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;


    @PostMapping("/employee")
    private Employee addEmployee(@Valid @RequestBody Employee employee){
        return employeeService.addEmployee(employee);
    }

    @GetMapping("/employee")
    private List<Employee> getEmployee(@RequestBody Employee employee){
        return employeeService.getEmployee(employee);
    }

    @GetMapping("/employee/{id}")
    private Employee getEmployeeById(@PathVariable("id") Long employeeId){
        return employeeService.getEmployeeById(employeeId);
    }

    @DeleteMapping("/employee/{id}")
    private String deleteEmployee(@PathVariable("id") Long employeeId){
        employeeService.deleteEmployee(employeeId);
        return "Employee deleted.";
    }

    @PutMapping("/employee/{id}")
    private Employee updateEmployee(@PathVariable("id") Long employeeId,
                                    @RequestBody Employee employee){
        return employeeService.updateEmployee(employeeId, employee);
    }

}
