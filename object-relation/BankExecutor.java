class BankExecutor
{
	public static void main(String[] args)
	{
		Bank bank1 = new Bank();
		bank1.bankId = 1;
		bank1.bankName = "SBI";
		bank1.bankLocation = "Hyderabad";

		AccountHolder acc1 = new AccountHolder();
		acc1.accountNumber = 101;
		acc1.holderName = "Preethi";
		acc1.balance = 50000;
		acc1.accountType = "Savings";

		bank1.accountHolder = acc1;
		bank1.getBankDetails();

		
		Bank bank2 = new Bank();
		bank2.bankId = 2;
		bank2.bankName = "HDFC";
		bank2.bankLocation = "Bangalore";

		AccountHolder acc2 = new AccountHolder();
		acc2.accountNumber = 102;
		acc2.holderName = "Ravi";
		acc2.balance = 60000;
		acc2.accountType = "Current";

		bank2.accountHolder = acc2;
		bank2.getBankDetails();

		
		Bank bank3 = new Bank();
		bank3.bankId = 3;
		bank3.bankName = "ICICI";
		bank3.bankLocation = "Chennai";

		AccountHolder acc3 = new AccountHolder();
		acc3.accountNumber = 103;
		acc3.holderName = "Anjali";
		acc3.balance = 70000;
		acc3.accountType = "Savings";

		bank3.accountHolder = acc3;
		bank3.getBankDetails();

		
		Bank bank4 = new Bank();
		bank4.bankId = 4;
		bank4.bankName = "Axis";
		bank4.bankLocation = "Delhi";

		AccountHolder acc4 = new AccountHolder();
		acc4.accountNumber = 104;
		acc4.holderName = "Kiran";
		acc4.balance = 80000;
		acc4.accountType = "Current";

		bank4.accountHolder = acc4;
		bank4.getBankDetails();

		
		Bank bank5 = new Bank();
		bank5.bankId = 5;
		bank5.bankName = "Canara";
		bank5.bankLocation = "Mumbai";

		AccountHolder acc5 = new AccountHolder();
		acc5.accountNumber = 105;
		acc5.holderName = "Sneha";
		acc5.balance = 90000;
		acc5.accountType = "Savings";

		bank5.accountHolder = acc5;
		bank5.getBankDetails();

		
		Bank bank6 = new Bank();
		bank6.bankId = 6;
		bank6.bankName = "Union Bank";
		bank6.bankLocation = "Pune";

		AccountHolder acc6 = new AccountHolder();
		acc6.accountNumber = 106;
		acc6.holderName = "Rahul";
		acc6.balance = 45000;
		acc6.accountType = "Current";

		bank6.accountHolder = acc6;
		bank6.getBankDetails();

		
		Bank bank7 = new Bank();
		bank7.bankId = 7;
		bank7.bankName = "Indian Bank";
		bank7.bankLocation = "Chennai";

		AccountHolder acc7 = new AccountHolder();
		acc7.accountNumber = 107;
		acc7.holderName = "Divya";
		acc7.balance = 52000;
		acc7.accountType = "Savings";

		bank7.accountHolder = acc7;
		bank7.getBankDetails();

		
		Bank bank8 = new Bank();
		bank8.bankId = 8;
		bank8.bankName = "PNB";
		bank8.bankLocation = "Delhi";

		AccountHolder acc8 = new AccountHolder();
		acc8.accountNumber = 108;
		acc8.holderName = "Arjun";
		acc8.balance = 61000;
		acc8.accountType = "Current";

		bank8.accountHolder = acc8;
		bank8.getBankDetails();

		
		Bank bank9 = new Bank();
		bank9.bankId = 9;
		bank9.bankName = "Kotak";
		bank9.bankLocation = "Mumbai";

		AccountHolder acc9 = new AccountHolder();
		acc9.accountNumber = 109;
		acc9.holderName = "Meena";
		acc9.balance = 72000;
		acc9.accountType = "Savings";

		bank9.accountHolder = acc9;
		bank9.getBankDetails();

		
		Bank bank10 = new Bank();
		bank10.bankId = 10;
		bank10.bankName = "Yes Bank";
		bank10.bankLocation = "Hyderabad";

		AccountHolder acc10 = new AccountHolder();
		acc10.accountNumber = 110;
		acc10.holderName = "Vikram";
		acc10.balance = 83000;
		acc10.accountType = "Current";

		bank10.accountHolder = acc10;
		bank10.getBankDetails();

		
		Bank bank11 = new Bank();
		bank11.bankId = 11;
		bank11.bankName = "IDBI";
		bank11.bankLocation = "Bangalore";

		AccountHolder acc11 = new AccountHolder();
		acc11.accountNumber = 111;
		acc11.holderName = "Pooja";
		acc11.balance = 91000;
		acc11.accountType = "Savings";

		bank11.accountHolder = acc11;
		bank11.getBankDetails();

		
		Bank bank12 = new Bank();
		bank12.bankId = 12;
		bank12.bankName = "Federal Bank";
		bank12.bankLocation = "Kochi";

		AccountHolder acc12 = new AccountHolder();
		acc12.accountNumber = 112;
		acc12.holderName = "Nikhil";
		acc12.balance = 40000;
		acc12.accountType = "Current";

		bank12.accountHolder = acc12;
		bank12.getBankDetails();

		
		Bank bank13 = new Bank();
		bank13.bankId = 13;
		bank13.bankName = "South Indian Bank";
		bank13.bankLocation = "Kerala";

		AccountHolder acc13 = new AccountHolder();
		acc13.accountNumber = 113;
		acc13.holderName = "Lakshmi";
		acc13.balance = 56000;
		acc13.accountType = "Savings";

		bank13.accountHolder = acc13;
		bank13.getBankDetails();

		
		Bank bank14 = new Bank();
		bank14.bankId = 14;
		bank14.bankName = "Karur Vysya";
		bank14.bankLocation = "Tamil Nadu";

		AccountHolder acc14 = new AccountHolder();
		acc14.accountNumber = 114;
		acc14.holderName = "Suresh";
		acc14.balance = 67000;
		acc14.accountType = "Current";

		bank14.accountHolder = acc14;
		bank14.getBankDetails();

		
		Bank bank15 = new Bank();
		bank15.bankId = 15;
		bank15.bankName = "Bandhan Bank";
		bank15.bankLocation = "Kolkata";

		AccountHolder acc15 = new AccountHolder();
		acc15.accountNumber = 115;
		acc15.holderName = "Anu";
		acc15.balance = 78000;
		acc15.accountType = "Savings";

		bank15.accountHolder = acc15;
		bank15.getBankDetails();

		
		Bank bank16 = new Bank();
		bank16.bankId = 16;
		bank16.bankName = "RBL Bank";
		bank16.bankLocation = "Mumbai";

		AccountHolder acc16 = new AccountHolder();
		acc16.accountNumber = 116;
		acc16.holderName = "Manoj";
		acc16.balance = 88000;
		acc16.accountType = "Current";

		bank16.accountHolder = acc16;
		bank16.getBankDetails();

		
		Bank bank17 = new Bank();
		bank17.bankId = 17;
		bank17.bankName = "City Union Bank";
		bank17.bankLocation = "Chennai";

		AccountHolder acc17 = new AccountHolder();
		acc17.accountNumber = 117;
		acc17.holderName = "Keerthi";
		acc17.balance = 49000;
		acc17.accountType = "Savings";

		bank17.accountHolder = acc17;
		bank17.getBankDetails();

		
		Bank bank18 = new Bank();
		bank18.bankId = 18;
		bank18.bankName = "Dhanlaxmi Bank";
		bank18.bankLocation = "Kerala";

		AccountHolder acc18 = new AccountHolder();
		acc18.accountNumber = 118;
		acc18.holderName = "Ramesh";
		acc18.balance = 53000;
		acc18.accountType = "Current";

		bank18.accountHolder = acc18;
		bank18.getBankDetails();

		Bank bank19 = new Bank();
		bank19.bankId = 19;
		bank19.bankName = "UCO Bank";
		bank19.bankLocation = "Kolkata";

		AccountHolder acc19 = new AccountHolder();
		acc19.accountNumber = 119;
		acc19.holderName = "Deepa";
		acc19.balance = 61000;
		acc19.accountType = "Savings";

		bank19.accountHolder = acc19;
		bank19.getBankDetails();
		
		Bank bank20 = new Bank();
		bank20.bankId = 20;
		bank20.bankName = "Central Bank";
		bank20.bankLocation = "Delhi";

		AccountHolder acc20 = new AccountHolder();
		acc20.accountNumber = 120;
		acc20.holderName = "Venu";
		acc20.balance = 70000;
		acc20.accountType = "Current";

		bank20.accountHolder = acc20;
		bank20.getBankDetails();
	}
}