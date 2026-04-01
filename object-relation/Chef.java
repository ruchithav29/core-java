class Chef
{
    int chefId;
    String chefName;
    String specialty;
    int experience; 
    String country;

    public void getChefDetails()
    {
        System.out.println("\nChef Details:");
        System.out.println("Chef Id: " + chefId);
        System.out.println("Chef Name: " + chefName);
        System.out.println("Specialty: " + specialty);
        System.out.println("Experience: " + experience + " years");
        System.out.println("Country: " + country);
    }
}