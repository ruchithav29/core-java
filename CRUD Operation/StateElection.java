class StateElection
{
	String PartyNames[] = new String[9];
	int index;
	
	//Add Operation
	public boolean addPartyNames(String partyName)
	{
	boolean isAddedPartyNames = false;
	if(partyName != null && !partyName.isEmpty()){
		PartyNames[index++] = partyName;
		isAddedPartyNames = true;
	}else
		System.out.println(partyName +"is not valid");
	return isAddedPartyNames;
	}
	
	public void getPartyNames()
	{
		System.out.println("\nState Election Party Names are...");
		for(String names : PartyNames)
		System.out.println(names);
	}
	
	//get operation
	public String getPartyByNames(String partyNames)
	{
		String name = null;
		for(String names : PartyNames){
			if(names == partyNames){
				name = names;
				
			}
		}
		if(name == null)
			System.out.println("\n"+ partyNames +" is not found ");
			
		return name;			
	}
	
	//update operation
	public boolean updatePartyNames(String existingPartyNames, String updatedPartyNames)
	{
		boolean isPartyNamesUpdated = false;
		for(int index=0; index<PartyNames.length; index++)
		{
			if(PartyNames[index] == existingPartyNames)
			{
				PartyNames[index] = updatedPartyNames;
				isPartyNamesUpdated = true;
			}
		}
		if(isPartyNamesUpdated == false)
		{
			System.out.println("\n" + existingPartyNames + " is not found ");
		}
		
		return isPartyNamesUpdated;
	
	}
	
	//Delete Operation
	public boolean deletePartyNames(String partyNames)
	{
		boolean isPartyNamesDeleted = false;

		for(int index = 0; index < PartyNames.length; index++)
		{
			if(PartyNames[index] != null && PartyNames[index].equals(partyNames))
			{
				PartyNames[index] = null;
				isPartyNamesDeleted = true;
				break;
			}
		}

		if(isPartyNamesDeleted == false)
		{
			System.out.println("\n" + partyNames + " is not found");
		}

		return isPartyNamesDeleted;
	}
	
}