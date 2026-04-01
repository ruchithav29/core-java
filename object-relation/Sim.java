class Sim
{
    String provider;
    long simNumber;
    String networkType;
    String plan;

    public void getSimDetails()
    {
        System.out.println("\nSIM Provider is " + provider);
        System.out.println("SIM Number is " + simNumber);
        System.out.println("Network Type is " + networkType);
        System.out.println("Plan is " + plan);
    }
}
