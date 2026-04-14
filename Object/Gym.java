class Gym
{
    int gymId;
    String gymName;
    String location;
    int membershipFee;
    int rating;
    Trainer trainer;

    public void getGymDetails()
    {
        System.out.println("\nGym Details:");
        System.out.println("Gym Id: " + gymId);
        System.out.println("Gym Name: " + gymName);
        System.out.println("Location: " + location);
        System.out.println("Membership Fee: " + membershipFee);
        System.out.println("Rating: " + rating);

        trainer.getTrainerDetails();
    }
}