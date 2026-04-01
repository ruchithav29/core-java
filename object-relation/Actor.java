class Actor
{
    int actorId;
    String actorName;
    String role;
    int age;
    String nationality;

    public void getActorDetails()
    {
        System.out.println("\nActor Details:");
        System.out.println("Actor Id: " + actorId);
        System.out.println("Actor Name: " + actorName);
        System.out.println("Role: " + role);
        System.out.println("Age: " + age);
        System.out.println("Nationality: " + nationality);
    }
}