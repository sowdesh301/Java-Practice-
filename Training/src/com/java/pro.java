package com.java;
import java.util.*;
class Book
{
	int id;
	String name;
	String author;
	int price;
	
	Book(int id,String name,String author, int price)
	{
		this.id=id;
		this.name=name;
		this.author=author;
		this.price=price;
		
	}
	
}

public class pro {
public static void main (String [] args)
{
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the Book Id:");
	int id = sc.nextInt();
	System.out.println("Enter the Book Name:");
	sc.nextLine();
	String name = sc.nextLine();
	System.out.println("Enter the Book Author:");
	String author = sc.nextLine();
	System.out.println("Enter the Book Price:");
	int price = sc.nextInt();
	Book book = new Book( id, name,author, price);
    System.out.println(book.id);
    System.out.println(book.name);
    System.out.println(book.author);
    System.out.println(book.price);
    
    

	
	
}
}
