class Trainer
{
    int trainerId;
    String trainerName;
    String specialization;
    int experience;
    String certification;

    public void getTrainerDetails()
    {
        System.out.println("\nTrainer Details:");
        System.out.println("Trainer Id: " + trainerId);
        System.out.println("Trainer Name: " + trainerName);
        System.out.println("Specialization: " + specialization);
        System.out.println("Experience: " + experience + " years");
        System.out.println("Certification: " + certification);
    }
}