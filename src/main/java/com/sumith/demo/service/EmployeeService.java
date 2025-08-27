package com.sumith.demo.service;

import com.sumith.demo.entity.Employee;

import java.util.List;

public interface EmployeeService {
    public Employee addEmployee(Employee employee);

    public List<Employee> getEmployee(Employee employee);

    public Employee getEmployeeById(Long employeeId);

    public void deleteEmployee(Long employeeId);

    public Employee updateEmployee(Long employeeId, Employee employee);
}
