class Door
{
    int doorId;
    String doorMaterial;
    String doorColor;
    double doorPrice;
    Lock lock;

    public void getDoorDetails()
    {
    System.out.println("\nDoor Details....");
    System.out.println("Door Id is : " + doorId);
    System.out.println("Door Material is : " + doorMaterial);
    System.out.println("Door Color is : " + doorColor);
    System.out.println("Door Price is : " + doorPrice);
    lock.getLockDetails();
    }
}