package com.example.springboot_Mysql.Controller;

import com.example.springboot_Mysql.Model.Employees;
import com.example.springboot_Mysql.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    //build create employee rest api
   @PostMapping
   public ResponseEntity<Employees> saveEmployee(@RequestBody Employees employees) {
    return new ResponseEntity<>(employeeService.SaveEmployee(employees), HttpStatus.CREATED);
   }
    // build get all employees REST API
    @GetMapping
    public List<Employees> getAllEmployees(){
        return employeeService.getAllEmployees();
    }

    // build get employee by id REST API
    // http://localhost:8080/api/employees/1
    @GetMapping("{id}")
    public ResponseEntity<Employees> getEmployeeById(@PathVariable("id") long id){
        return new ResponseEntity<>(employeeService.getEmployeeById(id), HttpStatus.OK);
    }

    // build update employee REST API
    // http://localhost:8080/api/employees/1
    @PutMapping("{id}")
    public ResponseEntity<Employees> updateEmployee(@PathVariable("id") long id,
                                                    @RequestBody Employees employees) {
      return new ResponseEntity<>(employeeService.udateEmployee(employees,id), HttpStatus.OK);
    }
    // build delete employee REST API
    // http://localhost:8080/api/employees/1
    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable("id") long id){
        employeeService.deleteEmployee(id);
        return new ResponseEntity<>("Employee Detail Successfully",HttpStatus.OK);
    }
}
