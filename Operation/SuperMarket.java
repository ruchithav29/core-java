class SuperMarket
{
	String ProductNames[] = new String[8];
	int index;
	
	//Add Operation
	public boolean addProductNames(String productName)
	{
	boolean isAddedProductNames = false;
	if(productName != null && !productName.isEmpty()){
		ProductNames[index++] = productName;
		isAddedProductNames = true;
	}else
		System.out.println(productName +"is not valid");
	return isAddedProductNames;
	}
	
	public void getProductNames()
	{
		System.out.println("\nSuper Market Product Names are...");
		for(String names : ProductNames)
		System.out.println(names);
	}
	
	//get operation
	public String getProductByNames(String productNames)
	{
		String name = null;
		for(String names : ProductNames){
			if(names == productNames){
				name = names;
				
			}
		}
		if(name == null)
			System.out.println("\n"+ productNames +" is not found ");
			
		return name;			
	}
	
	//update operation
	public boolean updateProductByNames(String existingProductNames, String updatedProductNames)
	{
		boolean isProductNamesUpdated = false;
		for(int index=0; index<ProductNames.length; index++)
		{
			if(ProductNames[index] == existingProductNames)
			{
				ProductNames[index] = updatedProductNames;
				isProductNamesUpdated = true;
			}
		}
		if(isProductNamesUpdated == false)
		{
			System.out.println("\n" + existingProductNames + " is not found ");
		}
		
		return isProductNamesUpdated;
	
	}
	
	//Delete Operation
	public boolean deleteProductNames(String productNames)
	{
		boolean isProductNamesDeleted = false;

		for(int index = 0; index < ProductNames.length; index++)
		{
			if(ProductNames[index] != null && ProductNames[index].equals(productNames))
			{
				ProductNames[index] = null;
				isProductNamesDeleted = true;
				break;
			}
		}

		if(isProductNamesDeleted == false)
		{
			System.out.println("\n" + productNames + " is not found");
		}

		return isProductNamesDeleted;
	}
	
}