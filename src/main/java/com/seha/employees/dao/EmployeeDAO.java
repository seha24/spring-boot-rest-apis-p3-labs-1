package com.seha.employees.dao;

import com.seha.employees.entity.Employee;

import java.util.List;

public interface EmployeeDAO {

    List<Employee> findAll();

}
