class PoliceStationExecutor
{
    public static void main(String[] args) {

        PoliceStation ref = new PoliceStation();

     boolean added =  ref.addCase("Theft");
        ref.addCase("Robbery");
        ref.addCase("Murder");
        ref.addCase("Kidnapping");
        ref.addCase("Fraud");
        ref.addCase("Cyber Crime");
        ref.addCase("Assault");
        ref.addCase("Burglary");
        ref.addCase("Drug Case");
        ref.addCase("Traffic Violation");
        ref.addCase("Domestic Violence");
        ref.addCase("Harassment");
        ref.addCase("Smuggling");
        ref.addCase("Arson");
        ref.addCase("Extortion");
        ref.addCase("Forgery");

        ref.getCases();
		
		String name = ref.getCasesByName("Cyber Crime");
		System.out.println("\n"+ name +" is available ");
		
		boolean updatedCaseName = ref.updateCaseName("Arson", "Arson Crime");
		System.out.println(updatedCaseName);
		
		boolean casesDeleted = ref.deleteCasesName("Extortion");
		System.out.println("Deleted : " + casesDeleted + "\n");
		
		ref.getCases();
    }
}