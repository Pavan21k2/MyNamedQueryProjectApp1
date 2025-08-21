package com.example.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.entity.Employee;
import com.example.repo.EmpoyeeRepository;

@Service
public class EmployeeService {

	private final EmpoyeeRepository employeeRepository;
	
	public EmployeeService(EmpoyeeRepository employeeRepository) {
		this.employeeRepository = employeeRepository;
	}
	
	
	
	public void saveEmployees() {
		
		

		    
		        List<Employee> employees = new ArrayList<>();

		        employees.add(new Employee(1L, "John Doe", "IT", 60000));
		        employees.add(new Employee(2L, "Jane Smith", "HR", 55000));
		        employees.add(new Employee(3L, "Michael Johnson", "Finance", 75000));
		        employees.add(new Employee(4L, "Emily Davis", "IT", 62000));
		        employees.add(new Employee(5L, "David Wilson", "Marketing", 58000));
		        employees.add(new Employee(6L, "Sarah Miller", "Finance", 80000));
		        employees.add(new Employee(7L, "James Brown", "IT", 72000));
		        employees.add(new Employee(8L, "Linda Taylor", "HR", 50000));
		        employees.add(new Employee(9L, "Robert Anderson", "Finance", 67000));
		        employees.add(new Employee(10L, "Patricia Thomas", "IT", 64000));
		        employees.add(new Employee(11L, "Charles Jackson", "Marketing", 59000));
		        employees.add(new Employee(12L, "Barbara White", "Finance", 83000));
		        employees.add(new Employee(13L, "Daniel Harris", "IT", 70000));
		        employees.add(new Employee(14L, "Jennifer Martin", "HR", 56000));
		        employees.add(new Employee(15L, "Matthew Thompson", "Finance", 77000));
		        employees.add(new Employee(16L, "Elizabeth Garcia", "IT", 65000));
		        employees.add(new Employee(17L, "Anthony Martinez", "Marketing", 61000));
		        employees.add(new Employee(18L, "Susan Robinson", "Finance", 85000));
		        employees.add(new Employee(19L, "Christopher Clark", "IT", 69000));
		        employees.add(new Employee(20L, "Mary Rodriguez", "HR", 53000));
		        employees.add(new Employee(21L, "Thomas Lewis", "Finance", 76000));
		        employees.add(new Employee(22L, "Karen Lee", "IT", 71000));
		        employees.add(new Employee(23L, "Paul Walker", "Marketing", 60000));
		        employees.add(new Employee(24L, "Nancy Hall", "Finance", 82000));
		        employees.add(new Employee(25L, "Mark Allen", "IT", 73000));

		        
		        employeeRepository.saveAll(employees);
		        
		        
		       // employees.forEach(System.out::println);
		   

		
		
	}
	
	
	public void findByName(String name) {
		
		Employee byName = employeeRepository.findByName(name);
		
		System.out.println(name);
		
	}
	
	public void findByDepartment(String dept) {
		
		List<Employee> byDepartment  = employeeRepository.findByDepartment(dept);
		
		byDepartment.forEach(System.out::println);
		
	}
	
	
	public void findBySalary(double salary) {
		
	List<Employee> bySalary	= employeeRepository.findBySalaryGreaterThan(salary);
	
	   bySalary.forEach(System.out::println);
	}
	
	
	public void addEmployees() {
		int count = employeeRepository.addEmployee(30, "Pavani", "Developer", 50000.00);
		int count1 = employeeRepository.addEmployee(31, "Pavan Kumar", " Java Developer", 65000.00);
		System.out.println("Inserted rows>>> " +count+ " " +count1);
	}
	
	public void deleteEmployeeByDepartment(String department) {
		
	int deleted	= employeeRepository.deleteByDepartment(department);
	System.out.println("Deleted Row >>>>" +deleted);
	}
	
	public void deleteEmployeeById(long id) {
		
		int deleted	= employeeRepository.deleteById(id);
		System.out.println("Deleted Row >>>>" +deleted);
		}
	
	
	public void updateById(long id, double salary) {
	int updatedById=	employeeRepository.updateSalary(id, salary);
		
	System.out.println("UPDATED SALARY>>>" +updatedById);
	
	System.out.println(id+ " "+salary);
	}
	
}
