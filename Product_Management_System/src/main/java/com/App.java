package com;
import java.util.Scanner;

import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App 
{
    public static void main( String[] args ) {
    	Scanner sc = new Scanner(System.in);
    	EntityManagerFactory factory = Persistence.createEntityManagerFactory("Product_Management_System");
    	ApplicationContext context = new AnnotationConfigApplicationContext(Product_Details.class);
    	Product_Details product = context.getBean(Product_Details.class);
    	boolean value = true;
        while (value) {
            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. Update Product Price");
            System.out.println("4. Delete Product");
            System.out.println("5. Display Product By Using Product Category");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                	product.Add_Product();
                    break;
                case 2:
                	product.View_All_Products();
                    break;
                case 3:
                	product.Update_Product_Price();
                    break;
                case 4:
                	product.Delete_Product();
                    break;
                case 5:
                    product.Display_Product_By_Using_Product_Category();
                    break;
                case 6:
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
