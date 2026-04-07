class DigitalZone
{
	String laptopBrandNames[] = new String[6];
	int index;
	
	//Add Operation
	public boolean addLaptopBrandNames(String brandName)
	{
		
		boolean isAddedBrandNames = false;
		if(index < laptopBrandNames.length){
		if(brandName != null && !brandName.isEmpty())
		{
			laptopBrandNames[index++] = brandName;
			isAddedBrandNames = true;
		}else
			System.out.println(brandName + "is not valid");
		}else
			System.out.println("This laptop Brand are not available...right now");
		
		return isAddedBrandNames;	
	}
	
	public void getLaptopBrandNames()
	{
		System.out.println("\nLaptop Brand Names are....");
		for(String names : laptopBrandNames)
		System.out.println(names);
	}
	
	//get operation
	public String getLaptopBrandByNames(String laptopBrandName)
	{
		String name = null;
		for(String laptopBrand : laptopBrandNames){
			if(laptopBrand == laptopBrandName){
				name = laptopBrand;
				
			}
		}
		if(name == null)
			System.out.println("\n"+ laptopBrandName +" is not found ");
			
		return name;			
	}
	
	//update operation
	public boolean updateLaptopBrandName(String existingLaptopBrandName, String updatedLaptopBrandName)
	{
		boolean isBrandNameUpdated = false;
		for(int index=0; index<laptopBrandNames.length; index++)
		{
			if(laptopBrandNames[index] == existingLaptopBrandName)
			{
				laptopBrandNames[index] = updatedLaptopBrandName;
				isBrandNameUpdated = true;
			}
		}
		if(isBrandNameUpdated == false)
		{
			System.out.println(existingLaptopBrandName + " is not found ");
		}
		
		return isBrandNameUpdated;
	}
	
	//Delete Operation
	public boolean deleteBrandNames(String brandName)
	{
		boolean isBrandNameDeleted = false;

		for(int index = 0; index < laptopBrandNames.length; index++)
		{
			if(laptopBrandNames[index] != null && laptopBrandNames[index].equals(brandName))
			{
				laptopBrandNames[index] = null;
				isBrandNameDeleted = true;
				break;
			}
		}

		if(isBrandNameDeleted == false)
		{
			System.out.println("\n" + brandName + " is not found");
		}

		return isBrandNameDeleted;
	}
}