package main;

public class MainApp {
	public static void main (String[] args) {
		// A. Create book1 and fill it via SETTERS
		Book book1 = new Book () ;
		book1 . setTitle (" Clean Code ") ;
		book1 . setAuthor (" Robert C. Martin ") ;
		book1 . setPrice (3200.0) ;
		
		// B. Create book2 and fill it via SETTERS
		Book book2 = new Book () ;
		book2 . setTitle (" Effective Java ") ;
		book2 . setAuthor (" Joshua Bloch ") ;
		book2 . setPrice (4500.0) ;
		
		// C. Display both
		System . out . println (" === Book 1 === ") ;
		book1 . displayInfo () ;
		
		System . out . println (" === Book 2 === ") ;
		book2 . displayInfo () ;
		
		// D. READ a value via GETTER
		System . out . println (" Book 1 price is: " + book1 . getPrice () + " DA") ;
		
		// E. MODIFY a value via SETTER
		book1 . setPrice (2900.0) ;
		System . out . println (" === Book 1 after price update === ") ;
		book1 . displayInfo () ;
		
		// F. Try to access a private field directly ( UNCOMMENT TO SEE ERROR )
		// book1 . price = -'
		
		Book book3 = new Book();
		
		book3.setAuthor("Malek Bennabie.");
		book3.setTitle("Fundaations of revival.");
		book3.setPrice(2500.0);
		book3.setYear(2005);
		
		System . out . println (" === Book 3 === ") ;
		book3.displayInfo();
		
		book2.setPrice(3999.0);
		
		System . out . println (" === Book 2 After Price Update === ") ;
		book2.displayInfo();
		
		System . out . println (" === Book 3 Displaying Using getters === ") ;
		
		System.out.println("My favorite book:");
		System.out.println(" Title-> " + book3.getTitle());
		System.out.println(" Author-> " + book3.getAuthor());
		System.out.println(" Price-> " + book3.getPrice() + " DA");
		System.out.println(" Year-> " + book3.getYear());

		
	}

}
