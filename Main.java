
public class MainApp {
	 public static void main(String[] args) {
		 
		// A. Create book1 and fill it via SETTERS
		  Book book1 = new Book();
		  book1.setTitle("Clean Code");
		  book1.setAuthor("Robert C. Martin");
		 book1.setPrice(3200.0);
                  book1.setYear(2007);
		 
		  // B. Create book2 and fill it via SETTERS
		  Book book2 = new Book();
		  book2.setTitle("Effective Java");
		  book2.setAuthor("Joshua Bloch");
		  book2.setPrice(4500.0);
                     book2.setYear(2008);
                  // C. Create book3 and fill it via SETTRS
		  Book book3 = new Book();
		  book3.setTitle("hallo worde");
		  book3.setAuthor("fatima");
		  book3.setPrice(8800.0);
		  book1.setYear(2009);
		// C. Display both

		  System.out.println("=== Book 1 ===");
		  book1.displayInfo();
		  System.out.println("=== Book 2 ===");
		  book2.displayInfo();
                    System.out.println("=== Book 3 ===");
		  book3.displayInfo(); 
		  // D. READ a value via GETTER
		  System.out.println("Book 1 price is: " + book1.getPrice() + " DA");
		  // E. MODIFY a value via SETTER
		  book1.setPrice(2900.0);
		  System.out.println("=== Book 1 after price update ===");
		  book1.displayInfo();
		  // F. Try to access a private field directly (UNCOMMENT TO ERROR)
		  // book1.price =-5.0; // Compile error: price has private
                      book2.setPrice(3999.0);
		  System.out.println("=== Book 2 ===");
		  book2.displayInfo();  		  
}
}
