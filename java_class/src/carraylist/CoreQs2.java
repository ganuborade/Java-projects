package carraylist;

import java.util.ArrayList;

public class CoreQs2
{
	public static void main(String[] args)
	{
		BookInventory b=new BookInventory();
		b.addBook(new Book(1,"Root couce","James", 599.99));
		b.addBook(new Book(2,"Invest in world","James", 299.99));
		b.addBook(new Book(3,"Spend lees save more","Lakshman", 125.00));
		b.addBook(new Book(4,"Where am i","Gurunanak", 350.00));
		
		b.printAllBooks();
		
		ArrayList<Book> t=b.findBooksByAuthor("James");
		System.out.println("Book written by James:");
		System.out.println(t);
		
		b.removeBookById(3);
		System.out.println("After removing book of id 3");
		b.printAllBooks();
		
		System.out.println("Most EXpensive Book is "+b.findMostExpensiveBook().tital+ " and price is "+b.findMostExpensiveBook().price);
		
		System.out.println("Total value of all the books :"+b.calculateTotalValue());
		
	}
	
}
class BookInventory
{
	public ArrayList<Book> librery=new ArrayList<Book>();
	
	public void addBook(Book book)
	{
		librery.add(book);
	}
	
	public void removeBookById(int bookId)
	{
		for(int i=0;i<librery.size();i++)
		{
			if(librery.get(i).bookId==bookId)
			{
				librery.remove(i);
				break;
			}
		}
	}
	
	public ArrayList<Book> findBooksByAuthor(String author)
	{
		ArrayList<Book> temp=new ArrayList<Book>();
		
		for(int i=0;i<librery.size();i++)
		{
			if(librery.get(i).author.equals(author))
			{
				temp.add(librery.get(i));
			}
		}
		return temp;
		
	}
	
	public Book findMostExpensiveBook()
	{
		Book expensive=null;
		double max=Double.MIN_VALUE;
		for(int i=0;i<librery.size();i++)
		{
			if(librery.get(i).price>max)
			{
				expensive=librery.get(i);
				max=librery.get(i).price;
			}
		}
		return expensive;
	}
	
	public double calculateTotalValue()
	{
		double sum=0;
		for(int i=0;i<librery.size();i++)
		{
			sum+=librery.get(i).price;
		}
		
		return sum;
	}
	
	public void printAllBooks()
	{
		for(Book b:librery)
		{
			System.out.println(b);
		}
	}
	
}
class Book
{
	int bookId;
	String tital;
	String author;
	double price;
	public Book(int bookId, String tital, String author, double price) 
	{
		this.bookId = bookId;
		this.tital = tital;
		this.author = author;
		this.price = price;
	}
	
	public String toString() {
		return "Book [bookId=" + bookId + ", tital=" + tital + ", author=" + author + ", price=" + price + "]";
	}
	
	
}