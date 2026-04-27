package com;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Book_Details book = new Book_Details();
        boolean value = true;
        while (value) {
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Update Book Price");
            System.out.println("4. Delete Book");
            System.out.println("5. Display Book By Title");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    book.Add_Book();
                    break;
                case 2:
                    book.View_All_Books();
                    break;
                case 3:
                    book.Update_Book_Price();
                    break;
                case 4:
                    book.Delete_Book();
                    break;
                case 5:
                    book.Display_Book_By_Title();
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