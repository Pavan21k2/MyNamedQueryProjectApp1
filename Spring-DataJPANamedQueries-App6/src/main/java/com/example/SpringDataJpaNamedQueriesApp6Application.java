package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.example.service.EmployeeService;

@SpringBootApplication
public class SpringDataJpaNamedQueriesApp6Application {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(SpringDataJpaNamedQueriesApp6Application.class, args);
		
		EmployeeService employeeService = 
				(EmployeeService) context.getBean("employeeService");
		
		//employeeService.saveEmployees();
		
		//employeeService.findByDepartment("IT");
		//employeeService.findBySalary(50000.00);
		
		//employeeService.addEmployees();
		
		//employeeService.deleteEmployeeByDepartment("Java Developer");
		//employeeService.deleteEmployeeById(31);
		employeeService.updateById(30, 80000.00);

}
}