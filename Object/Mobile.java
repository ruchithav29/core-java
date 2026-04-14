class Mobile
{
    String brand;
    String model;
    double price;
    String storage;
    Sim sim;

    public void getMobileDetails()
    {
        System.out.println("\nMobile Details.....");
        System.out.println("Brand is " + brand);
        System.out.println("Model is " + model);
        System.out.println("Price is " + price);
        System.out.println("Storage is " + storage);

		sim.getSimDetails();
    }
}