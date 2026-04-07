class IndianTestTeam
{
	String PlayersNames[] = new String[11];
	int index;
	
	//Add Operation
	public boolean addPlayersNames(String playersName)
	{
	boolean isAddedPlayersNames = false;
	if(playersName != null && !playersName.isEmpty()){
		PlayersNames[index++] = playersName;
		isAddedPlayersNames = true;
	}else
		System.out.println(playersName +"is not valid");
	return isAddedPlayersNames;
	}
	
	public void getPlayersNames()
	{
		System.out.println("\nIndian Test Team Players Names are...");
		for(String names : PlayersNames)
		System.out.println(names);
	}
	
	//get operation
	public String getPlayersByNames(String IndianPlayersName)
	{
		String name = null;
		for(String names : PlayersNames){
			if(names == IndianPlayersName){
				name = names;
				
			}
		}
		if(name == null)
			System.out.println("\n"+ IndianPlayersName +" is not found ");
			
		return name;			
	}
	
	//update operation
	public boolean updatePlayersName(String existingPlayersName, String updatedPlayersName)
	{
		boolean isPlayersNamesUpdated = false;
		for(int index=0; index<PlayersNames.length; index++)
		{
			if(PlayersNames[index] == existingPlayersName)
			{
				PlayersNames[index] = updatedPlayersName;
				isPlayersNamesUpdated = true;
			}
		}
		if(isPlayersNamesUpdated == false)
		{
			System.out.println(existingPlayersName + " is not found ");
		}
		
		return isPlayersNamesUpdated;
	
	}
	
	//Delete Operation
	public boolean deletePlayersName(String playersName)
	{
		boolean isPlayersNameDeleted = false;

		for(int index = 0; index < PlayersNames.length; index++)
		{
			if(PlayersNames[index] != null && PlayersNames[index].equals(playersName))
			{
				PlayersNames[index] = null;
				isPlayersNameDeleted = true;
				break;
			}
		}

		if(isPlayersNameDeleted == false)
		{
			System.out.println("\n" + playersName + " is not found");
		}

		return isPlayersNameDeleted;
	}
	
}