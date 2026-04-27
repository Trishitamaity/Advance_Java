package com;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Component;

@Component
@ComponentScan(basePackages = "com")
public class Employee_Database_Operations {
	@Autowired
	Database_Connections database_Connections;
	@Autowired
	@Qualifier("scannerBean1")
	Scanner sc;
	public void insert_employee_details() {
		Connection connection = database_Connections.mysql_db_connection();
		System.out.println("Enter employee id : ");
		int Employee_id = sc.nextInt();
		System.out.println("Enter employee name : ");
		String Employee_name = sc.next();
		System.out.println("Enter employee Salary : ");
		double Employee_salary = sc.nextDouble();
		System.out.println("Enter employee department number : ");
		int Employee_department_number = sc.nextInt();
		String query = "insert into employee_database.employee(Employee_Id, Employee_Name, Employee_Salary, Employee_deptno) values (?, ?, ?, ?)";
		try {
			PreparedStatement prepared_statement = connection.prepareStatement(query);
			System.out.println("Before setting values: " + prepared_statement);
			prepared_statement.setInt(1, Employee_id);
			prepared_statement.setString(2, Employee_name);
			prepared_statement.setDouble(3, Employee_salary);
			prepared_statement.setInt(4, Employee_department_number);
			System.out.println("After setting values: " + prepared_statement);
			int result = prepared_statement.executeUpdate();
			if(result != 0) {
				System.out.println("Data inserted successfully");
			}else {
				System.out.println("No data inserted");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	public void get_all_employees() {
        try {
            Connection connection = database_Connections.mysql_db_connection();
            String query = "SELECT * FROM employee";
            PreparedStatement ps = connection.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("Employee_id"));
                System.out.println("Name: " + rs.getString("Employee_name"));
                System.out.println("Salary: " + rs.getDouble("Employee_salary"));
                System.out.println("DeptNo: " + rs.getInt("Employee_Deptno"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void get_employee_by_id() {
        try {
        	Connection connection = database_Connections.mysql_db_connection();
            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();
            String query = "SELECT * FROM employee WHERE Employee_id=?";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                System.out.println("ID: " + rs.getInt("Employee_id"));
                System.out.println("Name: " + rs.getString("Employee_name"));
                System.out.println("Salary: " + rs.getDouble("Employee_salary"));
                System.out.println("DeptNo: " + rs.getInt("Employee_Deptno"));
            } else {
                System.out.println("Employee not found");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void update_salary_by_department_number() {
        try {
        	Connection connection = database_Connections.mysql_db_connection();
            System.out.print("Enter Department No: ");
            int deptno = sc.nextInt();
            System.out.print("Enter New Salary: ");
            double salary = sc.nextDouble();
            String query = "UPDATE employee SET Employee_salary=? WHERE Employee_Deptno=?";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setDouble(1, salary);
            ps.setInt(2, deptno);
            int result = ps.executeUpdate();
            if (result > 0) {
                System.out.println("Salary updated successfully");
            } else {
                System.out.println("No employees found in this department");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void delete_employee_by_id() {
        try {
        	Connection connection = database_Connections.mysql_db_connection();
            System.out.print("Enter Employee ID to delete: ");
            int id = sc.nextInt();
            String query = "DELETE FROM employee WHERE Employee_id=?";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1, id);
            int result = ps.executeUpdate();
            if (result > 0) {
                System.out.println("Employee deleted successfully");
            } else {
                System.out.println("Employee not found");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}