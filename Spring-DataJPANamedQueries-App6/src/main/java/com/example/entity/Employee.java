package com.example.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;

@Entity
@Table(name = "emposinformation")
@NamedQueries({
	
	@NamedQuery(name = "Employee.findByDepartment",  
			query = " SELECT e FROM Employee e WHERE e.department = : depart"),
	
	@NamedQuery(name = "Employee.findBySalaryGreaterThan",
	
			query = "SELECT e FROM Employee e WHERE e.salary >: salary"),
	
	@NamedQuery(name = "Employee.findByName",
	
			query = "SELECT e FROM Employee e WHERE e.name = : name")
})

public class Employee {

	
	public Employee() {
		
	}
	 @Id
	    private Long id;
	    private String name;
	    private String department;
	    private double salary;
		public Employee(Long id, String name, String department, double salary) {
			
			this.id = id;
			this.name = name;
			this.department = department;
			this.salary = salary;
		}
		public Long getId() {
			return id;
		}
		public String getName() {
			return name;
		}
		public String getDepartment() {
			return department;
		}
		public double getSalary() {
			return salary;
		}
		@Override
		public String toString() {
			return "Employee [id=" + id + ", name=" + name + ", department=" + department + ", salary=" + salary + "]";
		}
	    
	    
}
