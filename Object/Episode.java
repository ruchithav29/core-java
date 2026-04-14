class Episode
{
    int episodeId;
    String episodeTitle;
    int duration; 
    double rating;
    String language;

    public void getEpisodeDetails()
    {
        System.out.println("\nEpisode Details....");
        System.out.println("Episode Id : " + episodeId);
        System.out.println("Episode Title : " + episodeTitle);
        System.out.println("Duration : " + duration + " mins");
        System.out.println("Rating : " + rating);
        System.out.println("Language : " + language);
    }
}