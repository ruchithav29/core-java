class Hungama
{
	String showNames[] = new String[14];
	int index;
	
	//Add Operation
	public boolean addShowNames(String showName)
	{
	boolean isAddedShowNames = false;
	if(showName != null && !showName.isEmpty()){
		showNames[index++] = showName;
		isAddedShowNames = true;
	}else
		System.out.println(showName +"is not valid");
	return isAddedShowNames;
	}
	
	public void getShowNames()
	{
		System.out.println("\nHungama Show Names are...");
		for(String names : showNames)
		System.out.println(names);
	}
	
	//get operation
	public String getShowByNames(String hungamaShowName)
	{
		String name = null;
		for(String show : showNames){
			if(show == hungamaShowName){
				name = show;
				
			}
		}
		if(name == null)
			System.out.println("\n"+ hungamaShowName +" is not found ");
			
		return name;			
	}
	
	//update operation
	public boolean updateShowNames(String existingShowNames, String updatedShowNames)
	{
		boolean isShowNamesUpdated = false;
		for(int index=0; index<showNames.length; index++)
		{
			if(showNames[index] == existingShowNames)
			{
				showNames[index] = updatedShowNames;
				isShowNamesUpdated = true;
			}
		}
		if(isShowNamesUpdated == false)
		{
			System.out.println(existingShowNames + " is not found ");
		}
		
		return isShowNamesUpdated;
	
	}
	
	//Delete Operation
	public boolean deleteShowsName(String showName)
	{
		boolean isShowsNameDeleted = false;

		for(int index = 0; index < showNames.length; index++)
		{
			if(showNames[index] != null && showNames[index].equals(showName))
			{
				showNames[index] = null;
				isShowsNameDeleted = true;
				break;
			}
		}

		if(isShowsNameDeleted == false)
		{
			System.out.println("\n" + showName + " is not found");
		}

		return isShowsNameDeleted;
	}
	
}