class Property
{
    int propertyId;
    String propertyType;
    String location;
    int price;
    int area; 

    public void getPropertyDetails()
    {
        System.out.println("\nProperty Details:");
        System.out.println("Property Id: " + propertyId);
        System.out.println("Property Type: " + propertyType);
        System.out.println("Location: " + location);
        System.out.println("Price: " + price);
        System.out.println("Area: " + area + " sq ft");
    }
}