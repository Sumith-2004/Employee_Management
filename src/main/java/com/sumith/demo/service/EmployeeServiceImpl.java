package com.sumith.demo.service;

import com.sumith.demo.entity.Department;
import com.sumith.demo.entity.Employee;
import com.sumith.demo.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class EmployeeServiceImpl implements EmployeeService {
    @Autowired
    private EmployeeRepository employeeRepository;

    @Override
    public Employee addEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    @Override
    public List<Employee> getEmployee(Employee employee) {
        return employeeRepository.findAll();
    }

    @Override
    public Employee getEmployeeById(Long employeeId) {
        return employeeRepository.findById(employeeId).get();
    }

    @Override
    public void deleteEmployee(Long employeeId) {
        employeeRepository.deleteById(employeeId);
    }

    @Override
    public Employee updateEmployee(Long employeeId, Employee employee) {
        Employee emp = employeeRepository.findById(employeeId).get();
        if(Objects.nonNull(employee.getEmployeeName()) && !"".equalsIgnoreCase(employee.getEmployeeName())){
            emp.setEmployeeName(employee.getEmployeeName());
        }
        if(Objects.nonNull(employee.getEmployeeEmail()) && !"".equalsIgnoreCase(employee.getEmployeeEmail())){
            emp.setEmployeeEmail(employee.getEmployeeEmail());
        }
        if(Objects.nonNull(employee.getEmployeeSalary()) && !"".equalsIgnoreCase(employee.getEmployeeSalary())){
            emp.setEmployeeSalary(employee.getEmployeeSalary());
        }
        return employeeRepository.save(emp);
    }
}
