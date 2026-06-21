package service;

import model.Employee;
import model.Employees;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EmployeeManagerTest {

    @Test
    public void testGetAllEmployees() {

        EmployeeManager manager = new EmployeeManager();

        Employees employees = manager.getAllEmployees();

        assertNotNull(employees);
        assertNotNull(employees.getEmployees());
        assertTrue(employees.getEmployees().size() >= 3);
    }

    @Test
    public void testAddEmployee() {

        EmployeeManager manager = new EmployeeManager();

        int beforeSize =
                manager.getAllEmployees().getEmployees().size();

        Employee employee =
                new Employee("10",
                        "Test",
                        "User",
                        "test@gmail.com",
                        "Engineer");

        manager.addEmployee(employee);

        int afterSize =
                manager.getAllEmployees().getEmployees().size();

        assertEquals(beforeSize + 1, afterSize);
    }

    @Test
    public void testEmployeeData() {

        Employee employee =
                new Employee("100",
                        "Mohit",
                        "Kumar",
                        "mohit@gmail.com",
                        "Developer");

        assertEquals("100", employee.getEmployee_id());
        assertEquals("Mohit", employee.getFirst_name());
        assertEquals("Kumar", employee.getLast_name());
        assertEquals("mohit@gmail.com", employee.getEmail());
        assertEquals("Developer", employee.getTitle());
    }
}