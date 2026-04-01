class Factory
{
    int factoryId;
    String factoryName;
    String location;
    int totalWorkers;
    Machine machine;

    public void getFactoryDetails()
    {
        System.out.println("\nFactory Details....");
        System.out.println("Factory Id : " + factoryId);
        System.out.println("Factory Name : " + factoryName);
        System.out.println("Location : " + location);
        System.out.println("Total Workers : " + totalWorkers);

        machine.getMachineDetails();
    }
}