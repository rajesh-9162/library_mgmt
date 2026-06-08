package com.indravex.book;

public class Book {

	private String bookId;
	private String bookTitle;
	private String authorName;
	private double price;
	private int availableCopies;
	
	public Book() {
		
	}
	public Book(String bookId, String bookTitle,String authorName, double price, int availableCopies) {
		this.bookId = bookId;
		this.bookTitle = bookTitle;
		this.authorName = authorName;
		setPrice(price);
		setAvailableCopies(availableCopies);
		
	}
	public String getBookId() {
		return bookId;
	}
	public void setBookId(String bookId) {
		this.bookId = bookId;
	}
	public String getBookTitle() {
		return bookTitle;
	}
	public void setBookTitle(String bookTitle) {
		this.bookTitle = bookTitle;
	}
	public String getAuthorName() {
		return authorName;
	}
	public void setAuthorName(String authorName) {
		this.authorName = authorName;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		if(price > 0) {
			this.price = price;
		}else {
			System.out.println("please provide price grather than 0 " + bookId);
		}
	}
	public int getAvailableCopies() {
		return availableCopies;
	}
	public void setAvailableCopies(int availableCopies) {
		if(availableCopies >= 0) {
			this.availableCopies = availableCopies;
		}
		else {
			System.out.println("Available copies should not be negative: "+bookId);
		}
	}
	
	public void displayBookDetails() {
		System.out.println("Book Details");
		System.out.println("Book ID: "+bookId);
		System.out.println("Book Title: "+bookTitle);
		System.out.println("Author: "+authorName);
		System.out.println("Price: "+price);
		System.out.println("Available Copies: "+availableCopies);
	}
	
}
