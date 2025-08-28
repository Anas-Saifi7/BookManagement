package Com.BookManipulation;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
	
 public static void main(String[] args) {
	 
  Library library = new Library();
  Scanner sc = new Scanner(System.in);
 int choice;
 
  
  do {
	  System.out.println("1. Add Book");
	  System.out.println("2. Display all book details");
	  System.out.println("3. Serach Book by author");
	  System.out.println("4. Count number by books - by book name");
	  System.out.println("5. Exit");
	  System.out.println("Enter the choice:");
	   choice  = sc.nextInt();
	  sc.nextLine();
	  
	  switch(choice) {
	  case 1:
		  Book book = new Book();
		  System.out.print("Enter the is book no:");
		  book.setIsbnno(sc.nextInt());
		  sc.nextLine();
		  System.out.print("Enter the book name :");
		  book.setBookName(sc.nextLine());
		  System.out.print("Enter the author name:");
		  book.setAuthor(sc.nextLine());
		  library.addBook(book);
		  break;
		  
	  case 2:
		  ArrayList<Book> allBooks = library.viewAllBooks();
			  if(allBooks.isEmpty()) {
				  System.out.println("No books available in the library.");
			  }else {
				  for(Book b : allBooks) {
					  System.out.println("ISBOOK No:"+ b.getIsbnno()+ ", Book name : "+ b.getBookName()+ ", Author name:"+ b.getAuthor());
				  }
			  }
			  break;
		  
	  case 3:
		  System.out.println("Enter the Author name :");
		  String authorName = sc.nextLine();
		  ArrayList<Book> bookByAuthor = library.viewBooksByAuthor(authorName);
		  
		  if(bookByAuthor.isEmpty()) {
			  System.out.println("None of tge book published by Author"+ authorName);
		  }else {
			  for(Book b : bookByAuthor) {
				  System.out.println("ISBOOK No:"+ b.getIsbnno()+ ", Book name : "+ b.getBookName()+ ", Author name:"+ b.getAuthor());
			  }
		  }
		  break;
		  
	  case 4:
		  System.out.print("Enter the book name:");
		  String bookName = sc.nextLine();
		  int count = library.countnoofbook(bookName);
		  System.out.println("Count of books with the name'" + bookName +"':" + count );
		  break;
		  
	  case 5:
		  System.out.println("Exiting.....");
		  break;
		  
		  default:
			  System.out.println("Invalid choice. Please try again.");
	  }
	  
  }  while(choice!=5);
  
  }
}
  

