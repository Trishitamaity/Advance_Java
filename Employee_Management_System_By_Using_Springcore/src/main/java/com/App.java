package com;
import java.util.Scanner;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
    public static void main( String[] args ) {
        ApplicationContext context = new AnnotationConfigApplicationContext(Database_Connections.class);
        Employee_Database_Operations operations = context.getBean(Employee_Database_Operations.class);
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("1. Insert Employee");
            System.out.println("2. Get All Employees");
            System.out.println("3. Get Employee By ID");
            System.out.println("4. Update Salary By DeptNo");
            System.out.println("5. Delete Employee By ID");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    operations.insert_employee_details();
                    break;
                case 2:
                	operations.get_all_employees();
                    break;
                case 3:
                	operations.get_employee_by_id();
                    break;
                case 4:
                	operations.update_salary_by_department_number();
                    break;
                case 5:
                	operations.delete_employee_by_id();
                    break;
                case 6:
                    System.out.println("Exiting Program");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}