package Eployyeee;

import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EmployeeService service = new EmployeeService();

        int choice;

        do {

            System.out.println("\n==================================");
            System.out.println("      EMPLOYEE MANAGEMENT SYSTEM");
            System.out.println("==================================");

            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee By ID");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Search By Department");
            System.out.println("7. Highest Salary Employee");
            System.out.println("8. Sort Employees By Salary");
            System.out.println("9. Employee Count");
            System.out.println("10. Exit");

            System.out.print("\nEnter Your Choice: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

            case 1:

                System.out.print("Enter Employee ID: ");
                int id = Integer.parseInt(sc.nextLine());

                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Email: ");
                String email = sc.nextLine();

                System.out.print("Enter Department: ");
                String department = sc.nextLine();

                System.out.print("Enter Salary: ");
                double salary = Double.parseDouble(sc.nextLine());

                System.out.print("Enter Contact: ");
                String contact = sc.nextLine();

                Employee emp = new Employee(
                        id, name, email, department, salary, contact);

                service.addEmployee(emp);

                break;

            case 2:

                service.viewAllEmployees();

                break;

            case 3:

                System.out.print("Enter Employee ID: ");
                int searchId = Integer.parseInt(sc.nextLine());

                Employee found = service.searchEmployeeById(searchId);

                if (found != null) {
                    found.display();
                } else {
                    System.out.println("Employee not found!");
                }

                break;

            case 4:

                System.out.print("Enter Employee ID to Update: ");
                int updateId = Integer.parseInt(sc.nextLine());

                if (service.searchEmployeeById(updateId) != null) {

                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter New Email: ");
                    String newEmail = sc.nextLine();

                    System.out.print("Enter New Department: ");
                    String newDepartment = sc.nextLine();

                    System.out.print("Enter New Salary: ");
                    double newSalary = Double.parseDouble(sc.nextLine());

                    System.out.print("Enter New Contact: ");
                    String newContact = sc.nextLine();

                    service.updateEmployee(
                            updateId, newName, newEmail,
                            newDepartment, newSalary, newContact);

                } else {
                    System.out.println("Employee not found!");
                }

                break;

            case 5:

                System.out.print("Enter Employee ID to Delete: ");
                int deleteId = Integer.parseInt(sc.nextLine());

                service.deleteEmployee(deleteId);

                break;

            case 6:

                System.out.print("Enter Department: ");
                String dept = sc.nextLine();

                service.searchByDepartment(dept);

                break;

            case 7:

                service.highestSalaryEmployee();

                break;

            case 8:

                service.sortEmployeesBySalary();

                break;

            case 9:

                service.employeeCount();

                break;

            case 10:

                System.out.println("Thank you for using Employee Management System!");

                break;

            default:

                System.out.println("Invalid Choice! Try Again.");
            }

        } while (choice != 10);

        sc.close();
    }
}