package com;
import java.util.List;
import java.util.Scanner;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class Product_Details {
	public void Add_Product() {
		Scanner sc = new Scanner(System.in);
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("Product_Management_System");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		Product_Information product_information = new Product_Information();
		System.out.println("Enter product name : ");
		product_information.setName(sc.nextLine());
		System.out.println("Enter product category : ");
		product_information.setCategory(sc.nextLine());
		System.out.println("Enter product price : ");
		product_information.setPrice(sc.nextDouble());
		System.out.println(product_information);
		em.persist(product_information);
		System.out.println(em.contains(product_information));
		System.out.println("Product inserted");
		et.commit();
		em.close();
	}
    public void View_All_Products() {
    	Scanner sc = new Scanner(System.in);
		String select = "select product from Product_Information product";
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("Product_Management_System");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		Query query = em.createQuery(select);
		List<Product_Information> list = query.getResultList();
		System.out.println(list);
		et.commit();
		em.clear();
    }
    public void Update_Product_Price() {
    	Scanner sc = new Scanner(System.in);
		String update = "update Product_Information product set product.price = ?1 where product.id = ?2 and product.name = ?3";
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("Product_Management_System");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		Query query = em.createQuery(update);
		System.out.println("Enter product price : ");
		Double price = sc.nextDouble();
		query.setParameter(1, price);
		System.out.println("Enter product id : ");
		int product_id = sc.nextInt();
		query.setParameter(2, product_id);
		sc.nextLine();
		System.out.println("Enter product name : ");
		String name = sc.nextLine();
		query.setParameter(3, name);
		int result = query.executeUpdate();
		if(result != 0) {
			System.out.println("Product updated");
		}else {
			System.out.println("No product updated");
		}
		et.commit();
		em.clear();
    }
    public void Delete_Product() {
    	Scanner sc = new Scanner(System.in);
		String delete = "delete from Product_Information product where product.id = ?1";
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("Product_Management_System");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		Query query = em.createQuery(delete);
		System.out.println("Enter product id : ");
		int product_id = sc.nextInt();
		query.setParameter(1, product_id);
		int result = query.executeUpdate();
		if(result != 0) {
			System.out.println("Product deleted");
		}else {
			System.out.println("No product deleted");
		}
		et.commit();
		em.clear();
    }
    public void Display_Product_By_Using_Product_Category() {
    	Scanner sc = new Scanner(System.in);
		String select = "select product from Product_Information product where product.category = ?1";
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("Product_Management_System");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		Query query = em.createQuery(select);
		System.out.println("Enter product category : ");
		String title = sc.nextLine();
		query.setParameter(1, title);
		List<Product_Information> list = query.getResultList();
		System.out.println(list);
		et.commit();
		em.clear();
    }
}