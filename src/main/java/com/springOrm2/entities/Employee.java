package com.springOrm2.entities;

import org.hibernate.annotations.Columns;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="Emp_details")
public class Employee {
	@Id
	@Column(name="Emp_id")
	private int emp_Id;
	@Column(name="Name")
	private String name;
	@Column(name="PhoneNumber")
	private Long emp_phoneNum;
	@Column(name="City")
	private String emp_city;
	
	public Employee(int emp_Id, String name, Long emp_phoneNum, String emp_city) {
		super();
		this.emp_Id = emp_Id;
		this.name = name;
		this.emp_phoneNum = emp_phoneNum;
		this.emp_city = emp_city;
	}
	public Employee() {
		
	}
	public int getEmp_Id() {
		return emp_Id;
	}
	public void setEmp_Id(int emp_Id) {
		this.emp_Id = emp_Id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Long getEmp_phoneNum() {
		return emp_phoneNum;
	}
	public void setEmp_phoneNum(Long emp_phoneNum) {
		this.emp_phoneNum = emp_phoneNum;
	}
	public String getEmp_city() {
		return emp_city;
	}
	public void setEmp_city(String emp_city) {
		this.emp_city = emp_city;
	}
	@Override
	public String toString() {
		return "Employee [emp_Id=" + emp_Id + ", name=" + name + ", emp_phoneNum=" + emp_phoneNum + ", emp_city="
				+ emp_city + "]";
	}
	
	
	
	
	
	

}
