package Eployyeee;

import java.util.ArrayList;
import java.util.Comparator;

public class EmployeeService {

    ArrayList<Employee> employees = new ArrayList<>();

    // Add Employee
    public void addEmployee(Employee emp) {

        if (searchEmployeeById(emp.getId()) != null) {
            System.out.println("Employee ID already exists!");
            return;
        }

        employees.add(emp);
        System.out.println("Employee added successfully!");
    }

    // View All Employees
    public void viewAllEmployees() {

        if (employees.isEmpty()) {
            System.out.println("No employees found!");
            return;
        }

        for (Employee emp : employees) {
            emp.display();
        }
    }

    // Search Employee By ID
    public Employee searchEmployeeById(int id) {

        for (Employee emp : employees) {

            if (emp.getId() == id) {
                return emp;
            }
        }

        return null;
    }

    // Update Employee
    public void updateEmployee(int id, String name,
            String email, String department,
            double salary, String contact) {

        Employee emp = searchEmployeeById(id);

        if (emp != null) {

            emp.setName(name);
            emp.setEmail(email);
            emp.setDepartment(department);
            emp.setSalary(salary);
            emp.setContact(contact);

            System.out.println("Employee updated successfully!");

        } else {
            System.out.println("Employee not found!");
        }
    }

    // Delete Employee
    public void deleteEmployee(int id) {

        Employee emp = searchEmployeeById(id);

        if (emp != null) {
            employees.remove(emp);
            System.out.println("Employee deleted successfully!");
        } else {
            System.out.println("Employee not found!");
        }
    }

    // Search By Department
    public void searchByDepartment(String department) {

        boolean found = false;

        for (Employee emp : employees) {

            if (emp.getDepartment().equalsIgnoreCase(department)) {

                emp.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No employee found in this department!");
        }
    }

    // Highest Salary Employee
    public void highestSalaryEmployee() {

        if (employees.isEmpty()) {
            System.out.println("No employees found!");
            return;
        }

        Employee highest = employees.get(0);

        for (Employee emp : employees) {

            if (emp.getSalary() > highest.getSalary()) {
                highest = emp;
            }
        }

        System.out.println("Highest Salary Employee:");
        highest.display();
    }

    // Sort Employees By Salary
    public void sortEmployeesBySalary() {

        if (employees.isEmpty()) {
            System.out.println("No employees found!");
            return;
        }

        employees.sort(Comparator.comparingDouble(Employee::getSalary));

        System.out.println("Employees sorted by salary:");

        viewAllEmployees();
    }

    // Employee Count
    public void employeeCount() {

        System.out.println("Total Employees: " + employees.size());
    }
}