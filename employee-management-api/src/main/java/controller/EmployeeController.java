//package controller;
//
//import model.Employees;
//import service.EmployeeManager;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//@RestController
//public class EmployeeController {
//
//    @Autowired
//    private EmployeeManager employeeManager;
//
//    @GetMapping("/employees")
//    public Employees getEmployees() {
//        return employeeManager.getAllEmployees();
//    }
//}



package controller;

import model.Employee;
import model.Employees;
import service.EmployeeManager;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class EmployeeController {

    @Autowired
    private EmployeeManager employeeManager;

    @GetMapping("/employees")
    public Employees getEmployees() {
        return employeeManager.getAllEmployees();
    }

    @PostMapping("/employees")
    public String addEmployee(@RequestBody Employee employee) {

        employeeManager.addEmployee(employee);

        return "Employee added successfully";
    }
}