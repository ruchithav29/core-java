class Subscription
{
    int subId;
    String planType;
    int duration; 
    boolean isHD;
    int screens;

    public void getSubscriptionDetails()
    {
        System.out.println("\nSubscription Details....");
        System.out.println("Subscription Id : " + subId);
        System.out.println("Plan Type : " + planType);
        System.out.println("Duration : " + duration + " months");
        System.out.println("HD Available : " + isHD);
        System.out.println("No. of Screens : " + screens);
    }
}