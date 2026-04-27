package com;
import java.util.List;
import java.util.Scanner;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import Exception.InvalidCustomerDataException;

public class Customer_DAO implements Admin{
	public void Add_Customer() throws InvalidCustomerDataException {
		Scanner sc = new Scanner(System.in);
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("Customer_Management_System_By_Using_Hibernate");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		Customer_Information customer_information = new Customer_Information();
		System.out.println("Enter Customer Name : ");
		customer_information.setName(sc.nextLine());
		System.out.println("Enter Customer Email : ");
		customer_information.setEmail(sc.nextLine());
		System.out.println("Enter Customer Phone Number : ");
		customer_information.setPhone_number(sc.nextLong());
		System.out.println("Enter Customer Gender : ");
		customer_information.setGender(sc.next());
		System.out.println("Enter Customer Address : ");
		customer_information.setAddress(sc.next());
		System.out.println("Enter Customer Password : ");
		customer_information.setPassword(sc.next());
		System.out.println(customer_information);
		em.persist(customer_information);
		System.out.println(em.contains(customer_information));
		System.out.println("Customer data inserted");
		et.commit();
		em.close();
	}
    public void View_All_Customers() {
    	Scanner sc = new Scanner(System.in);
		String select = "select customer from Customer_Information customer";
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("Customer_Management_System_By_Using_Hibernate");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		Query query = em.createQuery(select);
		List<Customer_Information> list = query.getResultList();
		System.out.println(list);
		et.commit();
		em.clear();
    }
    public void Update_Customer_Email() throws InvalidCustomerDataException {
    	Scanner sc = new Scanner(System.in);
		String update = "update Customer_Information customer set customer.email = ?1 where customer.phone_number = ?2";
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("Customer_Management_System_By_Using_Hibernate");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		Query query = em.createQuery(update);
		System.out.println("Enter Customer Email : ");
		String email = sc.nextLine();
		query.setParameter(1, email);
		System.out.println("Enter Customer Phone Number : ");
		long phone_number = sc.nextLong();
		query.setParameter(2, phone_number);
		int result = query.executeUpdate();
		if(result != 0) {
			System.out.println("Customer data updated");
		}else {
			System.out.println("Customer data not updated");
		}
		et.commit();
		em.clear();
    }
    public void Delete_Customer() throws InvalidCustomerDataException {
    	Scanner sc = new Scanner(System.in);
		String delete = "delete from Customer_Information customer where customer.password = ?1";
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("Customer_Management_System_By_Using_Hibernate");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		Query query = em.createQuery(delete);
		System.out.println("Enter Customer Password : ");
		String password = sc.next();
		query.setParameter(1, password);
		int result = query.executeUpdate();
		if(result != 0) {
			System.out.println("Customer data deleted");
		}else {
			System.out.println("Customer data not deleted");
		}
		et.commit();
		em.clear();
    }
}