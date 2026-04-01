class Podcast
{
    int podcastId;
    String podcastName;
    String hostName;
    String category;
    int totalEpisodes;
    Guest guest;

    public void getPodcastDetails()
    {
        System.out.println("\nPodcast Details:");
        System.out.println("Podcast Id: " + podcastId);
        System.out.println("Podcast Name: " + podcastName);
        System.out.println("Host Name: " + hostName);
        System.out.println("Category: " + category);
        System.out.println("Total Episodes: " + totalEpisodes);

        guest.getGuestDetails();
    }
}