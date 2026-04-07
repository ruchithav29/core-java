class House
{
	String indoorGames[] = new String[6];
	int index;
	
	//Add Operation
	public boolean addIndoorGames(String indoorGame)
	{
		boolean isAddedIndoorGames = false;
		if(index < indoorGames.length)
		{
			if(indoorGame != null && !indoorGame.isEmpty())
			{
				indoorGames[index++] = indoorGame;
				isAddedIndoorGames = true;
			}else	
				System.out.println(indoorGame + "is not available");
		}else
			System.out.println("This Indoor Games are not playing in this House");
		return isAddedIndoorGames;	
	}
	
	public void getIndoorGames()
	{
		System.out.println("\nIndoor Games in this House are....");
		for(String games : indoorGames)
		System.out.println(games);
	}
	
	//get operation
	public String getIndoorGamesByNames(String indoorGamesName)
	{
		String name = null;
		for(String gamesName : indoorGames){
			if(gamesName == indoorGamesName){
				name = gamesName;
				
			}
		}
		if(name == null)
			System.out.println("\n"+ indoorGamesName +" is not found ");
			
		return name;			
	}
	
	//update operation
	public boolean updateIndoorGames(String existingIndoorGames, String updatedIndoorGames)
	{
		boolean isIndoorGamesUpdated = false;
		for(int index=0; index<indoorGames.length; index++)
		{
			if(indoorGames[index] == existingIndoorGames)
			{
				indoorGames[index] = updatedIndoorGames;
				isIndoorGamesUpdated = true;
			}
		}
		if(isIndoorGamesUpdated == false)
		{
			System.out.println(existingIndoorGames + " is not found ");
		}
		
		return isIndoorGamesUpdated;
	}
	
	//Delete Operation
	public boolean deleteIndoorGames(String indoorGame)
	{
		boolean isIndoorGameDeleted = false;

		for(int index = 0; index < indoorGames.length; index++)
		{
			if(indoorGames[index] != null && indoorGames[index].equals(indoorGame))
			{
				indoorGames[index] = null;
				isIndoorGameDeleted = true;
				break;
			}
		}

		if(isIndoorGameDeleted == false)
		{
			System.out.println("\n" + indoorGame + " is not found");
		}

		return isIndoorGameDeleted;
	}
	
}