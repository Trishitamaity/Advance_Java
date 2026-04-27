package Day_1;
import java.util.*;

public class Employee_Data {
	public static void main(String[] args) {
		List<Employee_Details> employees = new ArrayList<Employee_Details>();
		employees.add(new Employee_Details(101, "Arjun", 18000, 10, "arjun@gmail.com", 'M'));
	    employees.add(new Employee_Details(102, "Meena", 22000, 20, "meena@gmail.com", 'F'));
	    employees.add(new Employee_Details(103, "Ravi", 14000, 10, "ravi@gmail.com", 'M'));
	    employees.add(new Employee_Details(104, "Anitha", 25000, 30, "anitha@gmail.com", 'F'));
	    employees.add(new Employee_Details(105, "Kiran", 16000, 20, "kiran@gmail.com", 'M'));
	    employees.add(new Employee_Details(106, "Lakshmi", 30000, 10, "lakshmi@gmail.com", 'F'));
	    employees.add(new Employee_Details(107, "Sanjay", 12000, 30, "sanjay@gmail.com", 'M'));
	    employees.add(new Employee_Details(108, "Vikram", 28000, 20, "vikram@gmail.com", 'M'));
	    employees.add(new Employee_Details(109, "Divya", 19000, 10, "divya@gmail.com", 'F'));
	    employees.add(new Employee_Details(110, "Rahul", 15000, 30, "rahul@gmail.com", 'M'));
	    for(Employee_Details employee : employees) {
	    	System.out.println(employee);
	    }
	    System.out.println("---------------------------------------------------");
	    for(Employee_Details employee : employees) {
	    	if(employee.getSalary() > 15000) {
	    		System.out.println(employee);
	    	}
	    }
	    System.out.println("---------------------------------------------------");
	    int count_male = 0;
	    int count_female = 0;
	    for(Employee_Details employee : employees) {
	    	if(employee.getGender() == 'F') {
	    		count_female++;
	    	}else {
	    		count_male++;
	    	}
	    }
	    System.out.println("Male employees : " + count_male + " and " + "Female employees : " + count_female);
	    System.out.println("---------------------------------------------------");
	    Collections.sort(employees, new Comparator<Employee_Details>() {
	        @Override
	        public int compare(Employee_Details e1, Employee_Details e2) {
	            return Double.compare(e1.getSalary(), e2.getSalary());
	        }
	    });
	    for(Employee_Details employee : employees) {
	    	System.out.println(employee);
	    }
	    System.out.println("---------------------------------------------------");
	    for(Employee_Details employee : employees) {
	    	if(employee.getDept_no() == 10) {
	    		employee.setSalary(employee.getSalary() + ((employee.getSalary() * 10) / 100));
	    	}
	    }
	    for(Employee_Details employee : employees) {
	    	System.out.println(employee);
	    }
	    System.out.println("---------------------------------------------------");
	    double max = Integer.MIN_VALUE;
	    double min = Integer.MAX_VALUE;
	    for(int i = 0; i < employees.size(); i++) {
	    	if(max < employees.get(i).getSalary()) {
	    		max = employees.get(i).getSalary();
	    	}
	    }
	    System.out.println("Max :" + max);
	    System.out.println("---------------------------------------------------");
	    for(int i = 0; i < employees.size(); i++) {
	    	if(min > employees.get(i).getSalary()) {
	    		min = employees.get(i).getSalary();
	    	}
	    }
	    System.out.println("Min :" + min);
	    System.out.println("---------------------------------------------------");
	}
}