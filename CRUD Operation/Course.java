class Course
{
	//Add Operation
	String technologyNames[] = new String[15];
	int index;
	
	public boolean addTechnologyNames(String technologyName)
	{
	boolean isAddedTechnologyNames = false;
	if(technologyName != null && !technologyName.isEmpty()){
		technologyNames[index++] = technologyName;
		isAddedTechnologyNames = true;
	}else
		System.out.println(technologyName +"is not valid");
	return isAddedTechnologyNames;
	}
	
	public void getTechnologyNames()
	{
		System.out.println("\nTechnology Names in this course (JAVA) are...");
		for(String names : technologyNames)
		System.out.println(names);
	}
	
	//get operation
	public String getTechnologyByNames(String technology)
	{
		String name = null;
		for(String technologys : technologyNames){
			if(technologys == technology){
				name = technologys;
				
			}
		}
		if(name == null)
			System.out.println("\n"+ technology +" is not found ");
			
		return name;			
	}
	
	//update operation
	public boolean updateTechnology(String existingTechnology, String updatedTechnology)
	{
		boolean isTechnologyUpdated = false;
		for(int index=0; index<technologyNames.length; index++)
		{
			if(technologyNames[index] == existingTechnology)
			{
				technologyNames[index] = updatedTechnology;
				isTechnologyUpdated = true;
			}
		}
		if(isTechnologyUpdated == false)
		{
			System.out.println(existingTechnology + " is not found ");
		}
		
		return isTechnologyUpdated;
	}
	
	//Delete Operation
	public boolean deleteTechnologyNames(String technologyName)
	{
		boolean isTechnologyDeleted = false;

		for(int index = 0; index < technologyNames.length; index++)
		{
			if(technologyNames[index] != null && technologyNames[index].equals(technologyName))
			{
				technologyNames[index] = null;
				isTechnologyDeleted = true;
				break;
			}
		}

		if(isTechnologyDeleted == false)
		{
			System.out.println("\n" + technologyName + " is not found");
		}

		return isTechnologyDeleted;
	}
}