class Client
{
    int clientId;
    String clientName;
    String projectName;
    int projectDuration; // days
    double budget;

    public void getClientDetails()
    {
        System.out.println("\nClient Details....");
        System.out.println("Client Id : " + clientId);
        System.out.println("Client Name : " + clientName);
        System.out.println("Project Name : " + projectName);
        System.out.println("Project Duration : " + projectDuration + " days");
        System.out.println("Budget : " + budget);
    }
}