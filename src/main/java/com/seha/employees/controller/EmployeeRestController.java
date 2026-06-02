package com.seha.employees.controller;


import com.seha.employees.dao.EmployeeDAO;
import com.seha.employees.entity.Employee;
import com.seha.employees.request.EmployeeRequest;
import com.seha.employees.service.EmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@Tag(name = "Employee REST APIN endpoints", description = "operations related to employees")
public class EmployeeRestController {

    private EmployeeService employeeService;

    // --- constructor injection
    //@Autowired
    public EmployeeRestController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @Operation(summary = "Get all employees", description = "retrieve all employees")
    @ResponseStatus(HttpStatus.OK)
    @GetMapping()
    public List<Employee> findAll(){
        return employeeService.findAll();
    }

    @Operation(summary = "Get an employee", description = "retrieve an employee by id")
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/{employeeId}")
    public Employee getEmployeeById(@PathVariable @Min(value = 1) long employeeId){
        Employee employee1 = employeeService.findById(employeeId);
        return employee1;
    }

    @Operation(summary = "Create a new employee", description = "add a new employee")
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping()
    public Employee addEmployee(@Valid @RequestBody EmployeeRequest newEmployeeRequest) {
        Employee employee1 = employeeService.save(newEmployeeRequest);
        return employee1;
    }

    @Operation(summary = "Update an employee", description = "update details of an existing employee")
    @ResponseStatus(HttpStatus.OK)
    @PutMapping("/{employeeId}")
    public Employee updateEmployee(@PathVariable @Min(value = 1) long employeeId,
                                   @Valid @RequestBody EmployeeRequest newEmployeeRequest)
    {
        Employee employee1 = employeeService.update(employeeId, newEmployeeRequest);
        return employee1;
    }

    @Operation(summary = "Delete an employee", description = "remove an existing employee")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{employeeId}")
    public void deleteEmployee(@PathVariable @Min(value = 1) long employeeId){
        employeeService.deleteById(employeeId);
    }



}

