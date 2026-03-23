package com.example.springboot_Mysql.Service;

import com.example.springboot_Mysql.Model.Employees;

import java.util.List;

public interface EmployeeService {
    Employees SaveEmployee(Employees employees);
    List<Employees> getAllEmployees();
    Employees getEmployeeById(long id);
    Employees udateEmployee(Employees employees,long id);
    void deleteEmployee(long id);
}
