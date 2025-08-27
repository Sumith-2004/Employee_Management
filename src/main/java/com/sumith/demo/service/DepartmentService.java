package com.sumith.demo.service;

import com.sumith.demo.entity.Department;
import com.sumith.demo.error.DepartmentNotFoundException;

import java.util.List;

public interface DepartmentService {

    public List<Department> fetchDepartmentList();

    public Department saveDepartment(Department department);

    public Department fetchDepartmentById(Long departmentId) throws DepartmentNotFoundException;

    public void deleteDepartmentById(Long departmentId);

    public Department updateDepartment(Long departmentId, Department department);

    public Department fetchDepartmentByNamme(String departmentName);
}
