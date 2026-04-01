class PhonePay
{
String userName;
long phoneNumber;
String reward;
String security;
String upiId;
History history;

public void getPhonePayDetails()
{
System.out.println("\n"+"The PhonePay are.....");
System.out.println("The Name  is"+userName);
System.out.println("The number is "+phoneNumber);
System.out.println("The reward are "+reward);
System.out.println("The security type is "+security);
System.out.println("The upiId  is "+upiId);

history.getHistoryDetails();
}
}