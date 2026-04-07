class Movie
{
	String Caste[] = new String[9];
	int index;
	
	public boolean addCaste(String caste)
	{
	boolean isAddedCaste = false;
	if(caste != null && !caste.isEmpty()){
		Caste[index++] = caste;
		isAddedCaste = true;
	}else
		System.out.println(caste +"is not valid");
	return isAddedCaste;
	}
	
	public void getCaste()
	{
		System.out.println("\nStranger Things Series Caste are...");
		for(String names : Caste)
		System.out.println(names);
	}
	
	//get operation
	public String getCasteByName(String casteName)
	{
		String name = null;
		for(String names : Caste){
			if(names == casteName){
				name = names;
				
			}
		}
		if(name == null)
			System.out.println("\n"+ casteName +" is not found ");
			
		return name;			
	}
	
	//update operation
	public boolean updateCasteName(String existingCasteName, String updatedCasteName)
	{
		boolean isCasteNameUpdated = false;
		for(int index=0; index<Caste.length; index++)
		{
			if(Caste[index] == existingCasteName)
			{
				Caste[index] = updatedCasteName;
				isCasteNameUpdated = true;
			}
		}
		if(isCasteNameUpdated == false)
		{
			System.out.println(existingCasteName + " is not found ");
		}
		
		return isCasteNameUpdated;
	}
	
	//Delete Operation
	public boolean deleteCasteName(String casteName)
	{
		boolean isCasteNameDeleted = false;

		for(int index = 0; index < Caste.length; index++)
		{
			if(Caste[index] != null && Caste[index].equals(casteName))
			{
				Caste[index] = null;
				isCasteNameDeleted = true;
				break;
			}
		}

		if(isCasteNameDeleted == false)
		{
			System.out.println("\n" + casteName + " is not found");
		}

		return isCasteNameDeleted;
	}
}