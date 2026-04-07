class Olympic
{
	String SportsNames[] = new String[11];
	int index;
	
	public boolean addSportsNames(String sportsName)
	{
	boolean isAddedSportsNames = false;
	if(sportsName != null && !sportsName.isEmpty()){
		SportsNames[index++] = sportsName;
		isAddedSportsNames = true;
	}else
		System.out.println(sportsName +"is not valid");
	return isAddedSportsNames;
	}
	
	public void getSportsNames()
	{
		System.out.println("\nSports are registered in Olympic are...");
		for(String names : SportsNames)
		System.out.println(names);
	}
	
	//get operation
	public String getSportsByNames(String sports)
	{
		String name = null;
		for(String names : SportsNames){
			if(names == sports){
				name = names;
				
			}
		}
		if(name == null)
			System.out.println("\n"+ sports +" is not found ");
			
		return name;			
	}
	
	//update operation
	public boolean updateSportsName(String existingSportsName, String updatedSportsName)
	{
		boolean isSportsNameUpdated = false;
		for(int index=0; index<SportsNames.length; index++)
		{
			if(SportsNames[index] == existingSportsName)
			{
				SportsNames[index] = updatedSportsName;
				isSportsNameUpdated = true;
			}
		}
		if(isSportsNameUpdated == false)
		{
			System.out.println(updatedSportsName + " is not found ");
		}
		
		return isSportsNameUpdated;
	
	}
	
	//Delete Operation
	public boolean deleteSportsName(String sportsName)
	{
		boolean isSportsNameDeleted = false;

		for(int index = 0; index < SportsNames.length; index++)
		{
			if(SportsNames[index] != null && SportsNames[index].equals(sportsName))
			{
				SportsNames[index] = null;
				isSportsNameDeleted = true;
				break;
			}
		}

		if(isSportsNameDeleted == false)
		{
			System.out.println("\n" + sportsName + " is not found");
		}

		return isSportsNameDeleted;
	}
	
}