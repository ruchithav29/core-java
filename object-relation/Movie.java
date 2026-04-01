class Movie
{
    int movieId;
    String movieName;
    String genre;
    int duration;
    int rating;
    Actor actor;

    public void getMovieDetails()
    {
        System.out.println("\nMovie Details:");
        System.out.println("Movie Id: " + movieId);
        System.out.println("Movie Name: " + movieName);
        System.out.println("Genre: " + genre);
        System.out.println("Duration: " + duration + " mins");
        System.out.println("Rating: " + rating);

        actor.getActorDetails();
    }
}