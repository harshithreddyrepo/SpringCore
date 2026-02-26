package com.telusko.bean;

public class Employee {

	private Integer id;
	private String name;
	private Double salary;
	private String addr;
	public Employee(Integer id, String name, Double salary, String addr) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
		this.addr = addr;
		System.out.println("Parameterized constructor is invoked ");
	}
	
	public Employee() {
		System.out.println("Default constructor is invoked ");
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
	public void setAddr(String addr) {
		this.addr = addr;
	}

	public Integer getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public Double getSalary() {
		return salary;
	}

	public String getAddr() {
		return addr;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", salary=" + salary + ", addr=" + addr + "]";
	}
	
	
	
}
