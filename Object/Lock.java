class Lock
{
    int lockId;
    String lockType;
    String lockBrand;
    boolean isSmartLock;
    int warranty;

    public void getLockDetails()
    {
        System.out.println("\nLock Details....");
        System.out.println("Lock Id is : " + lockId);
        System.out.println("Lock Type is : " + lockType);
        System.out.println("Lock Brand is : " + lockBrand);
        System.out.println("Is Smart Lock : " + isSmartLock);
        System.out.println("Warranty : " + warranty + " years");
    }
}