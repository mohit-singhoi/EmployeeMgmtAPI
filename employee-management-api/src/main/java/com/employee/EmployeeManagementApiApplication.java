package com.employee;

import controller.EmployeeController;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import model.Employee;

@SpringBootApplication(scanBasePackages = {
        "controller",
        "service",
        "model"
})
public class EmployeeManagementApiApplication {

    private final EmployeeController employeeController;

	EmployeeManagementApiApplication(EmployeeController employeeController) {
		this.employeeController = employeeController;
	}

	public static void main(String[] args) {
        SpringApplication.run(EmployeeManagementApiApplication.class, args);
        
        Employee e = new Employee();
        System.out.println("Employee FName : " + e.getFirst_name());
        System.out.println("Employee LName : " + e.getLast_name());
        System.out.println("Employee Id : " + e.getEmployee_id());
        System.out.println("Employee Email : " + e.getEmail());
        System.out.println("Employee Role : " + e.getTitle());
    }
}
