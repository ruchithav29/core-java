class Country {
    String states[] = new String[29];
    int index;
	
	//Add Operation
    public boolean addState(String state) {
        boolean isStateAdded = false;

        if (index < states.length) {
            if (state != null && !state.isEmpty()) {
                states[index++] = state;
                isStateAdded = true;
            } else
                System.out.println(state + " is not valid");
		}else System.out.println("\nthis state is not avaliable");
            return isStateAdded;
        
    }

    public void getStates() {
        System.out.println("\nStates list are:");
        for (String state : states)
            System.out.println(state);
    }
	
	//get operation
	public String getStatesByNames(String StatesName)
	{
		String name = null;
		for(String State : states){
			if(State == StatesName){
				name = State;
				
			}
		}
		if(name == null)
			System.out.println("\n"+ StatesName +" is not found ");
			
		return name;			
	}
	
	//update operation
	public boolean updateStates(String existingStates, String updatedStates)
	{
		boolean isStatesUpdated = false;
		for(int index=0; index<states.length; index++)
		{
			if(states[index] == existingStates)
			{
				states[index] = updatedStates;
				isStatesUpdated = true;
			}
		}
		if(isStatesUpdated == false)
		{
			System.out.println("\n"+ existingStates + " is not found ");
		}
		
		return isStatesUpdated;
	}
	
	//Delete Operation
	public boolean deleteStates(String statesName)
	{
		boolean isStatesDeleted = false;

		for(int index = 0; index < states.length; index++)
		{
			if(states[index] != null && states[index].equals(statesName))
			{
				states[index] = null;
				isStatesDeleted = true;
				break;
			}
		}

		if(isStatesDeleted == false)
		{
			System.out.println("\n" + statesName + " is not found");
		}

		return isStatesDeleted;
	}
	
	
}