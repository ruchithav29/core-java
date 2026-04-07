class PetShop
{
	String accessories[] = new String[16];
	int index;
	
	//Add Operation
	public boolean addAccessories(String accessory)
	{
	boolean isAddedAccessories = false;
	if(accessory != null && !accessory.isEmpty()){
		accessories[index++] = accessory;
		isAddedAccessories = true;
	}else
		System.out.println(accessory +"is not valid");
	return isAddedAccessories;
	}
	
	public void getAccessories()
	{
		System.out.println("\nPetShop accessories are...");
		for(String names : accessories)
		System.out.println(names);
	}
	
	//get operation
	public String getAccessoriesByName(String accessoriesName)
	{
		String name = null;
		for(String names : accessories){
			if(names == accessoriesName){
				name = names;
				
			}
		}
		if(name == null)
			System.out.println("\n"+ accessoriesName +" is not found ");
			
		return name;			
	}
	
	//update operation
	public boolean updateAccessories(String existingAccessories, String updatedAccessories)
	{
		boolean isAccessoriesNameUpdated = false;
		for(int index=0; index<accessories.length; index++)
		{
			if(accessories[index] == existingAccessories)
			{
				accessories[index] = updatedAccessories;
				isAccessoriesNameUpdated = true;
			}
		}
		if(isAccessoriesNameUpdated == false)
		{
			System.out.println(updatedAccessories + " is not found ");
		}
		
		return isAccessoriesNameUpdated;
	
	}
	
	//Delete Operation
	public boolean deleteAccessories(String accessoriesName)
	{
		boolean isAccessoriesNameDeleted = false;

		for(int index = 0; index < accessories.length; index++)
		{
			if(accessories[index] != null && accessories[index].equals(accessoriesName))
			{
				accessories[index] = null;
				isAccessoriesNameDeleted = true;
				break;
			}
		}

		if(isAccessoriesNameDeleted == false)
		{
			System.out.println("\n" + accessoriesName + " is not found");
		}

		return isAccessoriesNameDeleted;
	}
	
}