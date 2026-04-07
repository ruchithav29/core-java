class MovieExecutor
{
	public static void main(String[]exe)
	{
	Movie names = new Movie();
	
	boolean added = names.addCaste("Eleven");
	System.out.println(added);
	
	added = names.addCaste("Mike Wheeler");
	System.out.println(added);
	
	added = names.addCaste("Will Byers");
	System.out.println(added);
	
	added = names.addCaste("Lucas Sinclair");
	System.out.println(added);
	
	added = names.addCaste("Max Mayfield");
	System.out.println(added);
	
	added = names.addCaste("Dustin hende");
	System.out.println(added);
	
	added = names.addCaste("Steve Harrinton");
	System.out.println(added);
	
	added = names.addCaste("Jin Hopper");
	System.out.println(added);
	
	added = names.addCaste("Robbin Buckley");
	System.out.println(added);
	
	names.getCaste();
	
	String name = names.getCasteByName("Max");
	System.out.println("\n"+ name +" is available ");
		
	boolean updatedCasteName = names.updateCasteName("Jin Hopper", "Hopper");
	System.out.println(updatedCasteName);
	
	boolean casteDeleted = names.deleteCasteName("Max Mayfield");
	System.out.println("Deleted : " + casteDeleted + "\n");
		
	names.getCaste();
	}
}