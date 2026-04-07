class ShowRoom
{
	String ManagerNames[] = new String[8];
	int index;
	
	//Add Operation
	public boolean addManagerNames(String managerName)
	{
	boolean isAddedManagerNames = false;
	if(managerName != null && !managerName.isEmpty()){
		ManagerNames[index++] = managerName;
		isAddedManagerNames = true;
	}else
		System.out.println(managerName +"is not valid");
	return isAddedManagerNames;
	}
	
	public void getManagerNames()
	{
		System.out.println("\nSalon Services are...");
		for(String names : ManagerNames)
		System.out.println(names);
	}
	
	//get operation
	public String getManagerByNames(String managersName)
	{
		String name = null;
		for(String names : ManagerNames){
			if(names == managersName){
				name = names;
				
			}
		}
		if(name == null)
			System.out.println("\n"+ managersName +" is not found ");
			
		return name;			
	}
	
	//update operation
	public boolean updateManagerName(String existingManagerName, String updatedManagerName)
	{
		boolean isManagerNameUpdated = false;
		for(int index=0; index<ManagerNames.length; index++)
		{
			if(ManagerNames[index] == existingManagerName)
			{
				ManagerNames[index] = updatedManagerName;
				isManagerNameUpdated = true;
			}
		}
		if(isManagerNameUpdated == false)
		{
			System.out.println("\n" + existingManagerName + " is not found ");
		}
		
		return isManagerNameUpdated;
	
	}
	
	//Delete Operation
	public boolean deleteManagersName(String managersName)
	{
		boolean isManagersNameDeleted = false;

		for(int index = 0; index < ManagerNames.length; index++)
		{
			if(ManagerNames[index] != null && ManagerNames[index].equals(managersName))
			{
				ManagerNames[index] = null;
				isManagersNameDeleted = true;
				break;
			}
		}

		if(isManagersNameDeleted == false)
		{
			System.out.println("\n" + managersName + " is not found");
		}

		return isManagersNameDeleted;
	}
	
}