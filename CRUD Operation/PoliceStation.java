class PoliceStation
{
    String caseNames[] = new String[16];
    int index;

    public boolean addCase(String caseName) {
        boolean isCaseAdded = false;

        if (index < caseNames.length) {
            if (caseName != null && !caseName.isEmpty()) {
                caseNames[index++] = caseName;
                isCaseAdded = true;
            } else
                System.out.println(caseName + " is not valid");
		}else 
			   System.out.println(caseName + " is not valid");

        return isCaseAdded;
        
    }

    public void getCases() {
        System.out.println("\nCase list are:");
        for (String Name : caseNames)
            System.out.println(Name);
    }
	
	//get operation
	public String getCasesByName(String cases)
	{
		String name = null;
		for(String names : caseNames){
			if(names == cases){
				name = names;
				
			}
		}
		if(name == null)
			System.out.println("\n"+ cases +" is not found ");
			
		return name;			
	}
	
	//update operation
	public boolean updateCaseName(String existingCaseName, String updatedCaseName)
	{
		boolean isCaseNameUpdated = false;
		for(int index=0; index<caseNames.length; index++)
		{
			if(caseNames[index] == existingCaseName)
			{
				caseNames[index] = updatedCaseName;
				isCaseNameUpdated = true;
			}
		}
		if(isCaseNameUpdated == false)
		{
			System.out.println("\n" + existingCaseName + " is not found ");
		}
		
		return isCaseNameUpdated;
	
	}
	
	//Delete Operation
	public boolean deleteCasesName(String casesName)
	{
		boolean isCasesNameDeleted = false;

		for(int index = 0; index < caseNames.length; index++)
		{
			if(caseNames[index] != null && caseNames[index].equals(casesName))
			{
				caseNames[index] = null;
				isCasesNameDeleted = true;
				break;
			}
		}

		if(isCasesNameDeleted == false)
		{
			System.out.println("\n" + casesName + " is not found");
		}

		return isCasesNameDeleted;
	}
}