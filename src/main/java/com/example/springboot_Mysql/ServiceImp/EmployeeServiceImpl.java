package com.example.springboot_Mysql.ServiceImp;

import com.example.springboot_Mysql.Exception.ResourceNotFoundException;
import com.example.springboot_Mysql.Model.Employees;
import com.example.springboot_Mysql.Repository.EmployeeRepository;
import com.example.springboot_Mysql.Service.EmployeeService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {
    private EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }
    @Override
    public Employees SaveEmployee(Employees employees) {
        return employeeRepository.save(employees);
    }

    @Override
    public List<Employees> getAllEmployees() {
        return employeeRepository.findAll();
    }

    @Override
    public Employees getEmployeeById(long id) {
        return employeeRepository.findById(id).orElseThrow(()->
                new ResourceNotFoundException("EMployee","Id",id));
    }

    @Override
    public Employees udateEmployee(Employees employees,long id) {
        // we need to check whether employee with given id is exist in DB or not
        Employees existingEmployee = employeeRepository.findById(id).orElseThrow(()->
                new ResourceNotFoundException("Employee","Id",id));
        existingEmployee.setFirstName(employees.getFirstName());
        existingEmployee.setLastName(employees.getLastName());
        existingEmployee.setEmail(employees.getEmail());
        employeeRepository.save(existingEmployee);
        return existingEmployee;
    }

    @Override
    public void deleteEmployee(long id) {
        // check whether a employee exist in a DB or not
        employeeRepository.findById(id).orElseThrow(()->
                new ResourceNotFoundException("Employee","Id",id));
        employeeRepository.deleteById(id);
    }
}
