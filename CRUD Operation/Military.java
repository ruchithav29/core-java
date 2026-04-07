class Military
{
	String weaponNames[] = new String[21];
	int index;
	
	//Add Operation
	public boolean addWeaponNames(String weaponName)
	{
	boolean isAddedWeaponNames = false;
	if(weaponName != null && !weaponName.isEmpty()){
		weaponNames[index++] = weaponName;
		isAddedWeaponNames = true;
	}else
		System.out.println(weaponName +"is not valid");
	return isAddedWeaponNames;
	}
	
	public void getWeaponNames()
	{
		System.out.println("\nMilitary weapon Names are...");
		for(String names : weaponNames)
		System.out.println(names);
	}
	
	//get operation
	public String getWeaponByNames(String weapons)
	{
		String name = null;
		for(String names : weaponNames){
			if(names == weapons){
				name = names;
				
			}
		}
		if(name == null)
			System.out.println("\n"+ weapons +" is not found ");
			
		return name;			
	}
	
	//update operation
	public boolean updateWeaponsName(String existingWeaponsName, String updatedWeaponsName)
	{
		boolean isWeaponsNameUpdated = false;
		for(int index=0; index<weaponNames.length; index++)
		{
			if(weaponNames[index] == existingWeaponsName)
			{
				weaponNames[index] = updatedWeaponsName;
				isWeaponsNameUpdated = true;
			}
		}
		if(isWeaponsNameUpdated == false)
		{
			System.out.println(existingWeaponsName + " is not found ");
		}
		
		return isWeaponsNameUpdated;
	
	}
	
	
	//Delete Operation
	public boolean deleteWeaponsName(String weaponsName)
	{
		boolean isWeaponsNameDeleted = false;

		for(int index = 0; index < weaponNames.length; index++)
		{
			if(weaponNames[index] != null && weaponNames[index].equals(weaponsName))
			{
				weaponNames[index] = null;
				isWeaponsNameDeleted = true;
				break;
			}
		}

		if(isWeaponsNameDeleted == false)
		{
			System.out.println("\n" + weaponsName + " is not found");
		}

		return isWeaponsNameDeleted;
	}
}