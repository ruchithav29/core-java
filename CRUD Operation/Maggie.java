class Maggie
{
	String Ingredients[] = new String[12];
	int index;
	
	public boolean addIngredients(String ingredient)
	{
	boolean isAddedIngredients = false;
	if(ingredient != null && !ingredient.isEmpty()){
		Ingredients[index++] = ingredient;
		isAddedIngredients = true;
	}else
		System.out.println(ingredient +"is not valid");
	return isAddedIngredients;
	}
	
	public void getIngredients()
	{
		System.out.println("\nMaggie Ingredients are...");
		for(String names : Ingredients)
		System.out.println(names);
	}
	
	//get operation
	public String getIngredientsByName(String ingredientsName)
	{
		String name = null;
		for(String ingredient : Ingredients){
			if(ingredient == ingredientsName){
				name = ingredient;
				
			}
		}
		if(name == null)
			System.out.println("\n"+ ingredientsName +" is not found ");
			
		return name;			
	}
	
	//update operation
	public boolean updateIngredients(String existingIngredients, String updatedIngredients)
	{
		boolean isIngredientsUpdated = false;
		for(int index=0; index<Ingredients.length; index++)
		{
			if(Ingredients[index] == existingIngredients)
			{
				Ingredients[index] = updatedIngredients;
				isIngredientsUpdated = true;
			}
		}
		if(isIngredientsUpdated == false)
		{
			System.out.println(existingIngredients + " is not found ");
		}
		
		return isIngredientsUpdated;
	
	}
	
	//Delete Operation
	public boolean deleteIngredients(String ingredientsName)
	{
		boolean isIngredientsDeleted = false;

		for(int index = 0; index < Ingredients.length; index++)
		{
			if(Ingredients[index] != null && Ingredients[index].equals(ingredientsName))
			{
				Ingredients[index] = null;
				isIngredientsDeleted = true;
				break;
			}
		}

		if(isIngredientsDeleted == false)
		{
			System.out.println("\n" + ingredientsName + " is not found");
		}

		return isIngredientsDeleted;
	}
	
	
}