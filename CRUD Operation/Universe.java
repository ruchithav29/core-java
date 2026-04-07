class Universe
{
	String Galaxies[] = new String[11];
	int index;
	
	//Add Operation
	public boolean addGalaxiesInfo(String galaxie)
	{
	boolean isAddedGalaxies = false;
	if(galaxie != null && !galaxie.isEmpty()){
		Galaxies[index++] = galaxie;
		isAddedGalaxies = true;
	}else
		System.out.println(galaxie +"is not valid");
	return isAddedGalaxies;
	}
	
	public void getGalaxiesInfo()
	{
		System.out.println("\nGalaxies in Universe are...");
		for(String names : Galaxies)
		System.out.println(names);
	}
	
	//get operation
	public String getGalaxiesByName(String galaxiesName)
	{
		String name = null;
		for(String names : Galaxies){
			if(names == galaxiesName){
				name = names;
				
			}
		}
		if(name == null)
			System.out.println("\n"+ galaxiesName +" is not found ");
			
		return name;			
	}
	
	//update operation
	public boolean updateGalaxiesByName(String existingGalaxiesName, String updatedGalaxiesName)
	{
		boolean isGalaxiesNameUpdated = false;
		for(int index=0; index<Galaxies.length; index++)
		{
			if(Galaxies[index] == existingGalaxiesName)
			{
				Galaxies[index] = updatedGalaxiesName;
				isGalaxiesNameUpdated = true;
			}
		}
		if(isGalaxiesNameUpdated == false)
		{
			System.out.println("\n" + existingGalaxiesName + " is not found ");
		}
		
		return isGalaxiesNameUpdated;
	
	}
	
	//Delete Operation
	public boolean deleteGalaxiesName(String galaxiesName)
	{
		boolean isGalaxiesNameDeleted = false;

		for(int index = 0; index < Galaxies.length; index++)
		{
			if(Galaxies[index] != null && Galaxies[index].equals(galaxiesName))
			{
				Galaxies[index] = null;
				isGalaxiesNameDeleted = true;
				break;
			}
		}

		if(isGalaxiesNameDeleted == false)
		{
			System.out.println("\n" + galaxiesName + " is not found");
		}

		return isGalaxiesNameDeleted;
	}
	
}