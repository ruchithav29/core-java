class Guest
{
    int guestId;
    String guestName;
    String profession;
    int age;
    String country;

    public void getGuestDetails()
    {
        System.out.println("\nGuest Details:");
        System.out.println("Guest Id: " + guestId);
        System.out.println("Guest Name: " + guestName);
        System.out.println("Profession: " + profession);
        System.out.println("Age: " + age);
        System.out.println("Country: " + country);
    }
}