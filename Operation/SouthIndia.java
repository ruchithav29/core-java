class SouthIndia
{
	String AirportNames[] = new String[9];
	int index;
	
	//Add Operation
	public boolean addAirportNames(String airportName)
	{
	boolean isAddedAirportNames = false;
	if(airportName != null && !airportName.isEmpty()){
		AirportNames[index++] = airportName;
		isAddedAirportNames = true;
	}else
		System.out.println(airportName +"is not valid");
	return isAddedAirportNames;
	}
	
	public void getAirportNames()
	{
		System.out.println("\nSouth Indian International Airports are...");
		for(String names : AirportNames)
		System.out.println(names);
	}
	
	//get operation
	public String getAirportByNames(String airportsName)
	{
		String name = null;
		for(String names : AirportNames){
			if(names == airportsName){
				name = names;
				
			}
		}
		if(name == null)
			System.out.println("\n"+ airportsName +" is not found ");
			
		return name;			
	}
	
	//update operation
	public boolean updateAirportNames(String existingAirportNames, String updatedAirportNames)
	{
		boolean isAirportNamesUpdated = false;
		for(int index=0; index<AirportNames.length; index++)
		{
			if(AirportNames[index] == existingAirportNames)
			{
				AirportNames[index] = updatedAirportNames;
				isAirportNamesUpdated = true;
			}
		}
		if(isAirportNamesUpdated == false)
		{
			System.out.println("\n" + existingAirportNames + " is not found ");
		}
		
		return isAirportNamesUpdated;
	
	}
	
	//Delete Operation
	public boolean deleteAirportNames(String airportsName)
	{
		boolean isAirportNamesDeleted = false;

		for(int index = 0; index < AirportNames.length; index++)
		{
			if(AirportNames[index] != null && AirportNames[index].equals(airportsName))
			{
				AirportNames[index] = null;
				isAirportNamesDeleted = true;
				break;
			}
		}

		if(isAirportNamesDeleted == false)
		{
			System.out.println("\n" + airportsName + " is not found");
		}

		return isAirportNamesDeleted;
	}
	
}