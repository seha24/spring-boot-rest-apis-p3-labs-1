package com.seha.employees.dao;

import com.seha.employees.entity.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class EmployeeDAOJpaImpl implements EmployeeDAO{

    private final EntityManager entityManager;

    // --- constructor injection
    //@Autowired
    public EmployeeDAOJpaImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public List<Employee> findAll() {

        //create query
        TypedQuery<Employee> query1 = entityManager.createQuery("from Employee", Employee.class);

        //execute query and get result
        var employees = query1.getResultList();

        //return result
        return employees;
    }

    @Override
    public Employee findById(long id) {

        //get employee
        Employee employee1 = entityManager.find(Employee.class, id);

        //return employee
        return employee1;
    }

    @Override
    public Employee save(Employee employee) {

        //merge:save or update employee [if id is 0 then it is a save, else it is an update]
        Employee dbEmployee1 =  entityManager.merge(employee);

        return dbEmployee1;
    }

    @Override
    public void deleteById(long id) {

        //get employee
        Employee employee1 = entityManager.find(Employee.class, id);

        //remove from db
        entityManager.remove(employee1);
    }
}
