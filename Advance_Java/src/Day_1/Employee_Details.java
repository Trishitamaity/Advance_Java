package Day_1;

public class Employee_Details {
    private int id;
    private String name;
    private double salary;
    private int dept_no;
    private String email;
    private char gender;
    public Employee_Details() {
    }
    public Employee_Details(int id, String name, double salary, int dept_no, String email, char gender){
        this.setId(id);
        this.setName(name);
        this.setSalary(salary);
        this.setDept_no(dept_no);
        this.setEmail(email);
        this.setGender(gender);
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public double getSalary() {
    	if(salary > 0) {
    		return salary;
    	}else {
    		System.out.println("Not sufficient balance");
    		return -1;
    	}
    }
    public void setSalary(double salary) {
        this.salary = salary;
    }
    public int getDept_no() {
        return dept_no;
    }
    public void setDept_no(int dept_no) {
        this.dept_no = dept_no;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public char getGender() {
        return gender;
    }
    public void setGender(char gender) {
        this.gender = gender;
    }
    @Override
    public String toString() {
        return id + "  " + name + "  " + salary + "  "+ dept_no + "  " + email + "  " + gender;
    }
}