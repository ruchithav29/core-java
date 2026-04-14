class Series
{
    int seriesId;
    String seriesName;
    String genre;
    int seasons;
    Episode episode;

    public void getSeriesDetails()
    {
        System.out.println("\nSeries Details....");
        System.out.println("Series Id : " + seriesId);
        System.out.println("Series Name : " + seriesName);
        System.out.println("Genre : " + genre);
        System.out.println("Seasons : " + seasons);

        episode.getEpisodeDetails();
    }
}