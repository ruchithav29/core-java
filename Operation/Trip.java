class Trip
{
	String Places[] = new String[13];
	int index;
	
	//Add Operation
	public boolean addPlaces(String place)
	{
	boolean isAddedPlaces = false;
	if(place != null && !place.isEmpty()){
		Places[index++] = place;
		isAddedPlaces = true;
	}else
		System.out.println(place +"is not valid");
	return isAddedPlaces;
	}
	
	public void getPlaces()
	{
		System.out.println("\nTrip Places are...");
		for(String names : Places)
		System.out.println(names);
	}
	
	//get operation
	public String getPlacesByNames(String placeNames)
	{
		String name = null;
		for(String names : Places){
			if(names == placeNames){
				name = names;
				
			}
		}
		if(name == null)
			System.out.println("\n"+ placeNames +" is not found ");
			
		return name;			
	}
	
	//update operation
	public boolean updatePlacesByNames(String existingPlacesNames, String updatedPlacesNames)
	{
		boolean isPlacesNamesUpdated = false;
		for(int index=0; index<Places.length; index++)
		{
			if(Places[index] == existingPlacesNames)
			{
				Places[index] = updatedPlacesNames;
				isPlacesNamesUpdated = true;
			}
		}
		if(isPlacesNamesUpdated == false)
		{
			System.out.println("\n" + existingPlacesNames + " is not found ");
		}
		
		return isPlacesNamesUpdated;
	
	}
	
	//Delete Operation
	public boolean deletePlacesNames(String placeNames)
	{
		boolean isPlacesNamesDeleted = false;

		for(int index = 0; index < Places.length; index++)
		{
			if(Places[index] != null && Places[index].equals(placeNames))
			{
				Places[index] = null;
				isPlacesNamesDeleted = true;
				break;
			}
		}

		if(isPlacesNamesDeleted == false)
		{
			System.out.println("\n" + placeNames + " is not found");
		}

		return isPlacesNamesDeleted;
	}
	
}