package com.hw1.model.vo;

public class Employee extends Person {
	private int salary;
	private String dept;
	
	public Employee() {
	}

	public Employee(String name, int age, double height, double weight, int salary, String dept) {
		super(name, age, height, weight);
		this.salary = salary;
		this.dept = dept;
	}
	
	public int getsalary() {
		return salary;
	}
	
	public void setsalary(int salary) {
		this.salary = salary;
	}
	
	public String getdept() {
		return dept;
	}
	public void setdept(String dept) {
		this.dept = dept;
	}
	@Override
	public String toString() {
		return super.toString() + ", salary : " + salary + ", dept : " + dept; 
	}
}
