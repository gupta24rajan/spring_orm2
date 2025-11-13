package com.springOrm2.Dao;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.springOrm2.entities.Employee;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

@Repository
@Transactional
public class EmployeeDaoImp implements EmployeeDao{

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public int insert(Employee emp) {
        entityManager.persist(emp);
        return 1;
    }

    @Override
    public Employee getEmployee(int emp_Id) {
        return entityManager.find(Employee.class, emp_Id);
    }

    // Correct method name to match interface exactly
    @Override
    public List<Employee> getAllEmployee() {
        return entityManager.createQuery("FROM Employee", Employee.class).getResultList();
    }

    @Override
    public void update(Employee emp) {
        entityManager.merge(emp);
    }

    @Override
    public void delete(int emp_Id) {
        Employee e = entityManager.find(Employee.class, emp_Id);
        if (e != null) {
            entityManager.remove(e);
        }
    }
}
