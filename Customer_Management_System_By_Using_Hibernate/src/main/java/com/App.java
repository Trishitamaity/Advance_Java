package com;
import java.util.Scanner;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import Exception.InvalidCustomerDataException;

public class App 
{
    public static void main( String[] args ) throws InvalidCustomerDataException {
    	Scanner sc = new Scanner(System.in);
    	EntityManagerFactory factory = Persistence.createEntityManagerFactory("Customer_Management_System_By_Using_Hibernate");
    	ApplicationContext context = new AnnotationConfigApplicationContext(Customer_DAO.class);
    	Customer_DAO customer = context.getBean(Customer_DAO.class);
    	boolean value = true;
        while (value) {
            System.out.println("1. Add New Customer");
            System.out.println("2. View All Customers");
            System.out.println("3. Update Customer Email by using Customer Mobile Number");
            System.out.println("4. Delete Customer by using Customer Password");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                	customer.Add_Customer();
                    break;
                case 2:
                	customer.View_All_Customers();
                    break;
                case 3:
                	customer.Update_Customer_Email();
                    break;
                case 4:
                	customer.Delete_Customer();
                    break;
                case 5:
                    value = false;
                    System.out.println("Exiting application");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        }
        sc.close();
    }
}