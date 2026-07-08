import java.util.ArrayList;
import java.util.Scanner;

public class EmployeePayrollSystem {

    static ArrayList<Employee> employees = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n====== EMPLOYEE PAYROLL SYSTEM ======");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addEmployee();
                    break;

                case 2:
                    viewEmployees();
                    break;

                case 3:
                    searchEmployee();
                    break;

                case 4:
                    deleteEmployee();
                    break;

                case 5:
                    System.out.println("Thank You!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

    static void addEmployee() {

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Basic Salary: ");
        double salary = sc.nextDouble();

        Employee emp = new Employee(id, name, salary);

        employees.add(emp);

        System.out.println("Employee Added Successfully!");
    }

    static void viewEmployees() {

        if (employees.isEmpty()) {
            System.out.println("No Employees Found.");
            return;
        }

        for (Employee emp : employees) {
            emp.displayEmployee();
        }
    }

    static void searchEmployee() {

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        boolean found = false;

        for (Employee emp : employees) {

            if (emp.getId() == id) {

                emp.displayEmployee();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Employee Not Found.");
        }
    }

    static void deleteEmployee() {

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        Employee removeEmp = null;

        for (Employee emp : employees) {

            if (emp.getId() == id) {
                removeEmp = emp;
                break;
            }
        }

        if (removeEmp != null) {

            employees.remove(removeEmp);

            System.out.println("Employee Deleted Successfully!");

        } else {

            System.out.println("Employee Not Found.");
        }
    }
}