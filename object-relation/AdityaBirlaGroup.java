class AdityaBirlaGroup
{
    int groupId;
    String chairmanName;
    String headquarters;
    double revenue;
    Rcb rcb;

    public void getGroupDetails()
    {
        System.out.println("\nAditya Birla Group Details....");
        System.out.println("Group Id : " + groupId);
        System.out.println("Chairman : " + chairmanName);
        System.out.println("Headquarters : " + headquarters);
        System.out.println("Revenue : " + revenue);

        rcb.getRcbDetails();
    }
}