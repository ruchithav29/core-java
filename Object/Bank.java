class Bank
{
	int bankId;
	String bankName;
	String bankLocation;
	AccountHolder accountHolder;

	public void getBankDetails()
	{
		System.out.println("\nBank Details....");
		System.out.println("Bank Id is: " + bankId);
		System.out.println("Bank Name is: " + bankName);
		System.out.println("Bank Location is: " + bankLocation);
		
		accountHolder.getAccountHolderDetails();
	}
}