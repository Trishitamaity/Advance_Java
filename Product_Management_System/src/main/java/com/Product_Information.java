package com;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "Product_Information_Table")
public class Product_Information {
	@Id
	@Column(name = "Product_Id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "Product_Name", nullable = false, unique = true)
    private String name;
	@Column(name = "Product_Category", nullable = false)
    private String category;
	@Column(name = "Product_Price", nullable = false)
    private double price;
	public Product_Information() {
	}
	public Product_Information(int id, String name, String category, double price) {
		this.id = id;
		this.name = name;
		this.category = category;
		this.price = price;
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
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	@Override
	public String toString() {
		return "Product_Information [id=" + id + ", name=" + name + ", category=" + category + ", price=" + price + "]";
	}
}