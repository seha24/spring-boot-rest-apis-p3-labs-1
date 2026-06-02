package com.seha.employees.dao;

import com.seha.employees.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    //use of spring data jpa
}
