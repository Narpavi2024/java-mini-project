package com.example.springboot_Mysql.Repository;

import com.example.springboot_Mysql.Model.Employees;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employees,Long> {
}
