class Spotify
{
	String SongsNames[] = new String[10];
	int index;
	
	//add Operation
	public boolean addSongsNames(String songsName)
	{
	boolean isAddedSongsNames = false;
	if(songsName != null && !songsName.isEmpty()){
		SongsNames[index++] = songsName;
		isAddedSongsNames = true;
	}else
		System.out.println(songsName +"is not valid");
	return isAddedSongsNames;
	}
	
	public void getSongsNames()
	{
		System.out.println("\nSonges are available in Spotify are...");
		for(String names : SongsNames)
		System.out.println(names);
	}
	
	//get operation
	public String getSongsByNames(String songName)
	{
		String name = null;
		for(String names : SongsNames){
			if(names == songName){
				name = names;
				
			}
		}
		if(name == null)
			System.out.println("\n"+ songName +" is not found ");
			
		return name;			
	}
	
	//update operation
	public boolean updateSongsNames(String existingSongsNames, String updatedSongsNames)
	{
		boolean isSongsNamesUpdated = false;
		for(int index=0; index<SongsNames.length; index++)
		{
			if(SongsNames[index] == existingSongsNames)
			{
				SongsNames[index] = updatedSongsNames;
				isSongsNamesUpdated = true;
			}
		}
		if(isSongsNamesUpdated == false)
		{
			System.out.println("\n" + existingSongsNames + " is not found ");
		}
		
		return isSongsNamesUpdated;
	
	}
	
	//Delete Operation
	public boolean deleteSongsNames(String songsNames)
	{
		boolean isSongsNamesDeleted = false;

		for(int index = 0; index < SongsNames.length; index++)
		{
			if(SongsNames[index] != null && SongsNames[index].equals(songsNames))
			{
				SongsNames[index] = null;
				isSongsNamesDeleted = true;
				break;
			}
		}

		if(isSongsNamesDeleted == false)
		{
			System.out.println("\n" + songsNames + " is not found");
		}

		return isSongsNamesDeleted;
	}
}