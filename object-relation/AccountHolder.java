class AccountHolder
{
	int accountNumber;
	String holderName;
	double balance;
	String accountType;

	public void getAccountHolderDetails()
	{
		System.out.println("\nAccount Holder Details....");
		System.out.println("Account Number is: " + accountNumber);
		System.out.println("Holder Name is: " + holderName);
		System.out.println("Balance is: " + balance);
		System.out.println("Account Type is: " + accountType);
	}
}