class Machine
{
    int machineId;
    String machineType;
    String brand;
    double cost;
    int power;

    public void getMachineDetails()
    {
        System.out.println("\nMachine Details....");
        System.out.println("Machine Id : " + machineId);
        System.out.println("Machine Type : " + machineType);
        System.out.println("Brand : " + brand);
        System.out.println("Cost : " + cost);
        System.out.println("Power : " + power + " HP");
    }
}