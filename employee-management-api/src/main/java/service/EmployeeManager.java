//package service;
//
//import model.Employee;
//import model.Employees;
//
//import org.springframework.stereotype.Service;
//
//import java.util.ArrayList;
//import java.util.List;
//
//@Service
//public class EmployeeManager {
//
//    public Employees getAllEmployees() {
//
//        List<Employee> list = new ArrayList<>();
//
//        list.add(new Employee("1", "Mohit", "Kumar",
//                "mohit@gmail.com", "Developer"));
//
//        list.add(new Employee("2", "Aman", "Sharma",
//                "aman@gmail.com", "Manager"));
//
//        list.add(new Employee("3", "Neha", "Singh",
//                "neha@gmail.com", "Analyst"));
//
//        return new Employees(list);
//    }
//}



package service;

import model.Employee;
import model.Employees;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeManager {

    private static List<Employee> employeeList = new ArrayList<>();

    static {
        employeeList.add(new Employee("1", "Mohit", "Kumar",
                "mohit@gmail.com", "Developer"));

        employeeList.add(new Employee("2", "Aman", "Sharma",
                "aman@gmail.com", "Manager"));

        employeeList.add(new Employee("3", "Neha", "Singh",
                "neha@gmail.com", "Analyst"));
    }

    public Employees getAllEmployees() {
        return new Employees(employeeList);
    }

    public void addEmployee(Employee employee) {
        employeeList.add(employee);
    }
}