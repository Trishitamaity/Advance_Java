package Stream_API;
import java.util.ArrayList;
import java.util.List;
import java.io.*;

public class Employee_Data {
	public static void main(String[] args) throws IOException {
		List<Employee_Details> employees = new ArrayList<Employee_Details>();
		employees.add(new Employee_Details(101, "Arjun", 18000, "arjun@gmail.com", 'M'));
	    employees.add(new Employee_Details(102, "Meena", 22000, "meena@gmail.com", 'F'));
	    employees.add(new Employee_Details(103, "Ravi", 14000, "ravi@gmail.com", 'M'));
	    employees.add(new Employee_Details(104, "Anitha", 25000, "anitha@gmail.com", 'F'));
	    employees.add(new Employee_Details(105, "Kiran", 9000, "kiran@gmail.com", 'M'));
	    employees.add(new Employee_Details(106, "Lakshmi", 30000, "lakshmi@gmail.com", 'F'));
	    employees.add(new Employee_Details(107, "Sanjay", 12000, "sanjay@gmail.com", 'M'));
	    employees.add(new Employee_Details(108, "Vikram", 28000, "vikram@gmail.com", 'M'));
	    employees.add(new Employee_Details(109, "Divya", 19000, "divya@gmail.com", 'F'));
	    employees.add(new Employee_Details(110, "Rahul", 15000, "rahul@gmail.com", 'M'));
	    long count_male = employees.stream().filter(emp -> emp.getGender() == 'M').count();
	    System.out.println("Number of male employees: " + count_male);
	    employees.stream().filter(emp -> emp.getSalary() < 10000).forEach(System.out::println);
	    employees.stream().filter(emp -> emp.getSalary() < 10000).forEach(emp -> System.out.println(emp.toString()));
	    employees.stream().filter(emp -> emp.getSalary() < 10000).forEach(emp -> {
	    	System.out.println("Employee Name : "+ emp.getName());	
	    	System.out.println("Employee Salary : "+ emp.getSalary());
	    	System.out.println("Employee Email : "+ emp.getEmail());
	    	System.out.println("Employee Gender : "+ emp.getGender());
	    });
	    FileWriter filewriter = new FileWriter("Employee.txt");
	    filewriter.write("Male employee count : " + count_male);
	    Employee_Details employee = employees.stream().max((emp1, emp2) -> Double.compare(emp1.getSalary(), emp2.getSalary())).get();
	    filewriter.write("\n" + "Employee id : " + employee.getId() + "\n" + "Employee name : " + employee.getName() + "\n" + "Employee salary : " + employee.getSalary() + "\n");
	    employees.stream().peek(emp -> emp.setSalary(emp.getSalary() * 1.05)).forEach(emp -> {
	    	try {
	    		filewriter.write(
	    				"Employee ID : " + emp.getId() + "\n" +
	                    "Employee Name : " + emp.getName() + "\n" +
	                    "Employee Salary : " + emp.getSalary() + "\n" +
	                    "Employee Email : " + emp.getEmail() + "\n" +
	                    "Employee Gender : " + emp.getGender() + "\n"
	    		);
	    	} catch (IOException e) {
	    		System.out.println(e.getMessage());
			}
	    });
	    filewriter.close();
	}
}