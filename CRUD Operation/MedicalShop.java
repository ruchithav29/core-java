class MedicalShop
{
	String MedicineNames[] = new String[10];
	int index;
	
	public boolean addMedicineNames(String medicineName)
	{
	boolean isAddedMedicineNames = false;
	if(medicineName != null && !medicineName.isEmpty()){
		MedicineNames[index++] = medicineName;
		isAddedMedicineNames = true;
	}else
		System.out.println(medicineName +"is not valid");
	return isAddedMedicineNames;
	}
	
	public void getMedicineNames()
	{
		System.out.println("\nMedicine are available in Medical Shop are...");
		for(String names : MedicineNames)
		System.out.println(names);
	}
	
	//get operation
	public String getMedicineByNames(String medicines)
	{
		String name = null;
		for(String names : MedicineNames){
			if(names == medicines){
				name = names;
				
			}
		}
		if(name == null)
			System.out.println("\n"+ medicines +" is not found ");
			
		return name;			
	}
	
	//update operation
	public boolean updateMedicineNames(String existingMedicineNames, String updatedMedicineNames)
	{
		boolean isMedicineNamesUpdated = false;
		for(int index=0; index<MedicineNames.length; index++)
		{
			if(MedicineNames[index] == existingMedicineNames)
			{
				MedicineNames[index] = updatedMedicineNames;
				isMedicineNamesUpdated = true;
			}
		}
		if(isMedicineNamesUpdated == false)
		{
			System.out.println(existingMedicineNames + " is not found ");
		}
		
		return isMedicineNamesUpdated;
	
	}
	
	//Delete Operation
	public boolean deleteMedicineNames(String medicineName)
	{
		boolean isMedicineNamesdeleted = false;

		for(int index = 0; index < MedicineNames.length; index++)
		{
			if(MedicineNames[index] != null && MedicineNames[index].equals(medicineName))
			{
				MedicineNames[index] = null;
				isMedicineNamesdeleted = true;
				break;
			}
		}

		if(isMedicineNamesdeleted == false)
		{
			System.out.println("\n" + medicineName + " is not found");
		}

		return isMedicineNamesdeleted;
	}
	
}