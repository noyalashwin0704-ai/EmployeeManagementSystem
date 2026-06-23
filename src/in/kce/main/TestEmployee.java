package in.kce.main;

import java.util.ArrayList;
import java.util.Scanner;

import in.kce.bean.Employee;
import in.kce.service.EmployeeService;

public class TestEmployee {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EmployeeService employeeService = new EmployeeService();

        System.out.println("===== Employee Management =====");
        System.out.println("1. Store Employee");
        System.out.println("2. Update Employee");
        System.out.println("3. Fetch One Employee");
        System.out.println("4. Fetch All Employees");
        System.out.println("5. Delete Employee");

        System.out.print("Enter your choice: ");
        int option = sc.nextInt();

        switch (option) {

        case 1:
            System.out.print("Enter Employee ID: ");
            int id1 = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Employee Name: ");
            String name1 = sc.nextLine();

            System.out.print("Enter Designation: ");
            String desig1 = sc.nextLine();

            boolean saveResult = employeeService.saveEmployee(id1, name1, desig1);

            if (saveResult) {
                System.out.println("Employee Stored Successfully");
            } else {
                System.out.println("Employee Not Stored");
            }
            break;

        case 2:
            System.out.print("Enter Employee ID to Update: ");
            int id2 = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter New Employee Name: ");
            String name2 = sc.nextLine();

            System.out.print("Enter New Designation: ");
            String desig2 = sc.nextLine();

            boolean updateResult = employeeService.updateEmployee(id2, name2, desig2);

            if (updateResult) {
                System.out.println("Employee Updated Successfully");
            } else {
                System.out.println("Employee Not Found");
            }
            break;

        case 3:
            System.out.print("Enter Employee ID to Fetch: ");
            int id3 = sc.nextInt();

            Employee emp = employeeService.getEmployee(id3);

            if (emp != null) {
                System.out.println("ID: " + emp.getEmpId());
                System.out.println("Name: " + emp.getEmpName());
                System.out.println("Designation: " + emp.getDesignation());
            } else {
                System.out.println("Employee Not Found");
            }
            break;

        case 4:
            ArrayList<Employee> list = employeeService.getAllEmployees();

            for (Employee e : list) {
                System.out.println(e.getEmpId() + " " + e.getEmpName() + " " + e.getDesignation());
            }
            break;

        case 5:
            System.out.print("Enter Employee ID to Delete: ");
            int id5 = sc.nextInt();

            boolean deleteResult = employeeService.deleteEmployee(id5);

            if (deleteResult) {
                System.out.println("Employee Deleted Successfully");
            } else {
                System.out.println("Employee Not Found");
            }
            break;

        default:
            System.out.println("Invalid Choice");
        }

        sc.close();
    }
}