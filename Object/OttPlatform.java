class OttPlatform
{
    int platformId;
    String platformName;
    String platformType;
    double monthlyPrice;
    Subscription subscription;

    public void getPlatformDetails()
    {
        System.out.println("\nOTT Platform Details....");
        System.out.println("Platform Id : " + platformId);
        System.out.println("Platform Name : " + platformName);
        System.out.println("Platform Type : " + platformType);
        System.out.println("Monthly Price : " + monthlyPrice);

        subscription.getSubscriptionDetails();
    }
}