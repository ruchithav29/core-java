class Library
{
	String BookNames[] = new String[13];
	int index;
	
	//Add Operation
	public boolean addBookNames(String bookName)
	{
	boolean isAddedBookNames = false;
	if(bookName != null && !bookName.isEmpty()){
		BookNames[index++] = bookName;
		isAddedBookNames = true;
	}else
		System.out.println(bookName +"is not valid");
	return isAddedBookNames;
	}
	
	public void getBookNames()
	{
		System.out.println("\nBook are available in Library are...");
		for(String names : BookNames)
		System.out.println(names);
	}
	
	//get operation
	public String getBookByNames(String booksName)
	{
		String name = null;
		for(String books : BookNames){
			if(books == booksName){
				name = books;
				
			}
		}
		if(name == null)
			System.out.println("\n"+ booksName +" is not found ");
			
		return name;			
	}
	
	//update operation
	public boolean updateBooksName(String existingBooksName, String updatedBooksName)
	{
		boolean isBooksNameUpdated = false;
		for(int index=0; index<BookNames.length; index++)
		{
			if(BookNames[index] == existingBooksName)
			{
				BookNames[index] = updatedBooksName;
				isBooksNameUpdated = true;
			}
		}
		if(isBooksNameUpdated == false)
		{
			System.out.println(existingBooksName + " is not found ");
		}
		
		return isBooksNameUpdated;
	
	}
	
	//Delete Operation
	public boolean deleteBooksName(String booksName)
	{
		boolean isBooksNameDeleted = false;

		for(int index = 0; index < BookNames.length; index++)
		{
			if(BookNames[index] != null && BookNames[index].equals(booksName))
			{
				BookNames[index] = null;
				isBooksNameDeleted = true;
				break;
			}
		}

		if(isBooksNameDeleted == false)
		{
			System.out.println("\n" + booksName + " is not found");
		}

		return isBooksNameDeleted;
	}
	
	
}