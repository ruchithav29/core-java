class Person
{
    int personId;
    String personName;
    int age;
    String address;
    GovernmentIdentificationCard card;

    public void getPersonDetails()
    {
        System.out.println("\nPerson Details:");
        System.out.println("Person Id: " + personId);
        System.out.println("Person Name: " + personName);
        System.out.println("Age: " + age);
        System.out.println("Address: " + address);

        card.getCardDetails();
    }
}