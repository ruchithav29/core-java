class Remote
{
    int remoteId;
    String brand;
    String type;
    int batteryCapacity;
    String color;

    public void getRemoteDetails()
    {
        System.out.println("\nRemote Details:");
        System.out.println("Remote Id: " + remoteId);
        System.out.println("Brand: " + brand);
        System.out.println("Type: " + type);
        System.out.println("Battery Capacity: " + batteryCapacity + " mAh");
        System.out.println("Color: " + color);
    }
}