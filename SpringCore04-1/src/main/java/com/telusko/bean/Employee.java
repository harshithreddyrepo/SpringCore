package com.telusko.bean;

public class Employee {

	private Integer id;
	private String name;
	private Double salary;
	private Department dept;
	
	
	
	public Employee() {
		super();
		System.out.println("Employee bean is created");
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setSalary(Double salary) {
		this.salary = salary;
	}
	public void setDept(Department dept) {
		this.dept = dept;
	}
	
	
}
