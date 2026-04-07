class LibraryExecutor
{
	public static void main(String[]exe)
	{
	Library names = new Library();
	
	boolean added = names.addBookNames("Ramayana");
	System.out.println(added);
	
	added = names.addBookNames("Poor daddy Rich daddy");
	System.out.println(added);
	
	added = names.addBookNames("Power of your subConsicous Mind");
	System.out.println(added);
	
	added = names.addBookNames("The Secret");
	System.out.println(added);
	
	added = names.addBookNames("Atomic Habits");
	System.out.println(added);
	
	added = names.addBookNames("Think and Grow Rich");
	System.out.println(added);
	
	added = names.addBookNames("Clean Code");
	System.out.println(added);
	
	added = names.addBookNames("The Alchemist");
	System.out.println(added);
	
	added = names.addBookNames("The Hobbit");
	System.out.println(added);
	
	added = names.addBookNames("The book Thief");
	System.out.println(added);
	
	added = names.addBookNames("Life of Pi");
	System.out.println(added);
	
	added = names.addBookNames("cant Hurt Me");
	System.out.println(added);
	
	added = names.addBookNames("Ikigai");
	System.out.println(added);
		
	names.getBookNames();
	
	String name = names.getBookByNames("Ikigai");
	System.out.println("\n"+ name +" is available\n");
		
	boolean updatedBookNames = names.updateBooksName("The Book Thief", "Deep Work");
	System.out.println(updatedBookNames);
	
	boolean booksDeleted = names.deleteBooksName("The Hobbit");
	System.out.println("Deleted : " + booksDeleted + "\n");
		
	names.getBookNames();
	
	}
}