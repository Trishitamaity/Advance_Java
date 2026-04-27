package com;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import Exception.InvalidCustomerDataException;

@Entity
@Table(name = "Customer_Information")
public class Customer_Information {
	@Id
	@Column(name = "Customer_Id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "Customer_Name", nullable = false)
    private String name;
	@Column(name = "Customer_Email", nullable = false, unique = true)
    private String email;
	@Column(name = "Customer_Phone_Number", nullable = false, unique = true, length = 10)
    private long phone_number;
	@Column(name = "Customer_Gender", nullable = false)
    private String gender;
	@Column(name = "Customer_Address", nullable = false)
    private String address;
	@Column(name = "Customer_Password", nullable = false, unique = true)
	private String password;
    public Customer_Information() {
    }
    public Customer_Information(int id, String name, String email, long phone_number, String gender, String address, String password) throws InvalidCustomerDataException {
		this.id = id;
		this.name = name;
		setEmail(email);
		setPhone_number(phone_number);
		this.gender = gender;
		this.address = address;
		setPassword(password);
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
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) throws InvalidCustomerDataException {
		if(Validator.emailValidate(email)){
            this.email = email;
        }else{
        	throw new InvalidCustomerDataException("Invalid Email");
        }
	}
	public long getPhone_number() {
		return phone_number;
	}
	public void setPhone_number(long phone_number) throws InvalidCustomerDataException {
		if(Validator.mobileValidate(phone_number)){
            this.phone_number = phone_number;
        }else{
        	throw new InvalidCustomerDataException("Invalid Mobile Number");
        }
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) throws InvalidCustomerDataException {
		if(Validator.passwordValidate(password)){
            this.password = password;
        }else{
        	throw new InvalidCustomerDataException("Invalid Password");
        }
	}
	@Override
	public String toString() {
		return "Customer_Information [id =" + id + ", name =" + name + ", email =" + email + ", phone_number =" + phone_number + ", gender =" + gender + ", address =" + address + ", password =" + password + "]";
	}
}