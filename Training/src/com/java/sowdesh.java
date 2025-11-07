package com.java;
import java.util.*;
class Deemo
{
	int id;
	String name;
	String author;
	int price;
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
	public String getAuthor() {
		return author;
	}
	public void setAuthor(String author) {
		this.author = author;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	
}

public class sowdesh {
	public static void main(String [] args)

	{
		Scanner sc = new Scanner(System.in);
		Deemo books = new Deemo();
		System.out.println("Enter the Book Id:");
		books.setId(sc.nextInt());
		System.out.println("Enter the Book Name:");
		sc.nextLine();
		books.setName(sc.nextLine());
		System.out.println("Enter the Book Author:");
		books.setAuthor(sc.nextLine());
		System.out.println("Enter the Book Price:");
		books.setPrice(sc.nextInt());
		
		
		System.out.println(books.getId());
		System.out.println(books.getName());
		System.out.println(books.getAuthor());
		System.out.println(books.getPrice());

	}

}
