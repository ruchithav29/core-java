class RealEstate
{
    int estateId;
    String companyName;
    String ownerName;
    int totalProjects;
    Property property;

    public void getRealEstateDetails()
    {
        System.out.println("\nReal Estate Details:");
        System.out.println("Estate Id: " + estateId);
        System.out.println("Company Name: " + companyName);
        System.out.println("Owner Name: " + ownerName);
        System.out.println("Total Projects: " + totalProjects);

        property.getPropertyDetails();
    }
}