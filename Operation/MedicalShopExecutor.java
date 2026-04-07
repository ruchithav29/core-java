class MedicalShopExecutor
{
	public static void main(String[]exe)
	{
	MedicalShop names = new MedicalShop();
	
	boolean added = names.addMedicineNames("Paracetamol");
	System.out.println(added);
	
	added = names.addMedicineNames("Ibuprofen");
	System.out.println(added);
	
	added = names.addMedicineNames("Amoxicillin");
	System.out.println(added);
	
	added = names.addMedicineNames("Atorvastatin");
	System.out.println(added);
	
	added = names.addMedicineNames("Metformin");
	System.out.println(added);
	
	added = names.addMedicineNames("Lisinopril");
	System.out.println(added);
	
	added = names.addMedicineNames("Levothyroxine");
	System.out.println(added);
	
	added = names.addMedicineNames("Omeprazole");
	System.out.println(added);
	
	added = names.addMedicineNames("Amlodipine");
	System.out.println(added);
	
	added = names.addMedicineNames("Albuterol");
	System.out.println(added);
		
	names.getMedicineNames();
	
	String name = names.getMedicineByNames("Omeprazole");
	System.out.println("\n"+ name +" is available ");
		
	boolean updatedMedicineNames = names.updateMedicineNames("Lisinopril", "Dolo 650");
	System.out.println(updatedMedicineNames);
	
	boolean medicineDeleted = names.deleteMedicineNames("Ibuprofen");
	System.out.println("Deleted : " + medicineDeleted + "\n");
		
	names.getMedicineNames();
	
	}
}