class Tv
{
    int tvId;
    String tvBrand;
    String tvType;
    int screenSize;
    int price;
    Remote remote;

    public void getTvDetails()
    {
        System.out.println("\nTV Details:");
        System.out.println("TV Id: " + tvId);
        System.out.println("TV Brand: " + tvBrand);
        System.out.println("TV Type: " + tvType);
        System.out.println("Screen Size: " + screenSize + " inches");
        System.out.println("Price: " + price);

        remote.getRemoteDetails();
    }
}