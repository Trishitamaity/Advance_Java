package com;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Column;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;

@Entity
@Table(name = "Book_Information_Table")
public class Book_Information {
	@Id
	@Column(name = "Book_Id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int book_id;
	@Column(name = "Book_Title", nullable = false, unique = true)
	private String title;
	@Column(name = "Book_Author", nullable = false)
	private String author;
	@Column(name = "Book_Price", nullable = false)
	private double price;
	public Book_Information() {
	}
    public Book_Information(int bookk_id, String title, String author, double price) {
        this.book_id = book_id;
        this.title = title;
        this.author = author;
        this.price = price;
    }
	public int getBook_id() {
        return book_id;
    }
    public void setBook_id(int book_id) {
        this.book_id = book_id;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getAuthor() {
        return author;
    }
    public void setAuthor(String author) {
        this.author = author;
    }
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }
	@Override
	public String toString() {
		return "Book_Information [book_id=" + book_id + ", title=" + title + ", author=" + author + ", price=" + price + "]";
	}
}