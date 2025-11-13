package com.springOrm2.Dao;

import java.util.List;

import com.springOrm2.entities.Employee;

public interface EmployeeDao {
	
	int insert(Employee emp);
	 Employee getEmployee(int emp_Id);
	    void update(Employee emp);
	    void delete(int emp_Id);
		List<Employee> getAllEmployee();
		

}
