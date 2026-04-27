package com;
import java.util.List;
import java.util.Scanner;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class Book_Details implements Admin_Request {
	public void Add_Book() {
		Scanner sc = new Scanner(System.in);
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("Book_Management_System");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		Book_Information book_information = new Book_Information();
		System.out.println("Enter book title : ");
		book_information.setTitle(sc.nextLine());
		System.out.println("Enter book author : ");
		book_information.setAuthor(sc.nextLine());
		System.out.println("Enter book price : ");
		book_information.setPrice(sc.nextDouble());
		System.out.println(book_information);
		System.out.println("Before persist : " + em.contains(book_information));
		em.persist(book_information);
		System.out.println("After persist : " + em.contains(book_information));
		System.out.println("Data inserted");
		et.commit();
		em.close();
	}
	public void View_All_Books() {
		Scanner sc = new Scanner(System.in);
		String select = "select book from Book_Information book";
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("Book_Management_System");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		Query query = em.createQuery(select);
		List<Book_Information> list = query.getResultList();
		System.out.println(list);
		et.commit();
		em.clear();
	}
    public void Update_Book_Price() {
    	Scanner sc = new Scanner(System.in);
		String update = "update Book_Information book set book.price = ?1 where book.book_id = ?2 and book.author = ?3";
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("Book_Management_System");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		Query query = em.createQuery(update);
		System.out.println("Enter book price : ");
		Double price = sc.nextDouble();
		query.setParameter(1, price);
		System.out.println("Enter book id : ");
		int book_id = sc.nextInt();
		query.setParameter(2, book_id);
		sc.nextLine();
		System.out.println("Enter book author : ");
		String author = sc.nextLine();
		query.setParameter(3, author);
		int result = query.executeUpdate();
		if(result != 0) {
			System.out.println("Data updated");
		}else {
			System.out.println("No data updated");
		}
		et.commit();
		em.clear();
    }
    public void Delete_Book() {
    	Scanner sc = new Scanner(System.in);
		String delete = "delete from Book_Information book where book.book_id = ?1";
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("Book_Management_System");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		Query query = em.createQuery(delete);
		System.out.println("Enter book id : ");
		int book_id = sc.nextInt();
		query.setParameter(1, book_id);
		int result = query.executeUpdate();
		if(result != 0) {
			System.out.println("Data deleted");
		}else {
			System.out.println("No data deleted");
		}
		et.commit();
		em.clear();
    }
    public void Display_Book_By_Title() {
    	Scanner sc = new Scanner(System.in);
		String select = "select book from Book_Information book where book.title = ?1";
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("Book_Management_System");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		Query query = em.createQuery(select);
		System.out.println("Enter book title : ");
		String title = sc.nextLine();
		query.setParameter(1, title);
		Object result = query.getSingleResult();
		System.out.println(result);
		et.commit();
		em.clear();
    }
}