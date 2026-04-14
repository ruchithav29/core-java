class SeriesExe 
{
    public static void main(String[] args)
	{
        Series s1 = new Series();
        s1.seriesId = 1;
        s1.seriesName = "Stranger Things";
        s1.genre = "Sci-Fi";
        s1.seasons = 4;

        Series s2 = new Series();
        s2.seriesId = 2;
        s2.seriesName = "Money Heist";
        s2.genre = "Crime";
        s2.seasons = 5;

        
        Series s3 = new Series();
        s3.seriesId = 3;
        s3.seriesName = "Breaking Bad";
        s3.genre = "Drama";
        s3.seasons = 5;

        Series s4 = new Series();
        s4.seriesId = 4;
        s4.seriesName = "Game of Thrones";
        s4.genre = "Fantasy";
        s4.seasons = 8;

        Series s5 = new Series();
        s5.seriesId = 5;
        s5.seriesName = "Dark";
        s5.genre = "Thriller";
        s5.seasons = 3;
		
		
		Series s6 = new Series();
		s6.seriesId = 6;
		s6.seriesName = "Friends";
		s6.genre = "Comedy";
		s6.seasons = 10;

		Series s7 = new Series();
		s7.seriesId = 7;
		s7.seriesName = "The Witcher";
		s7.genre = "Fantasy";
		s7.seasons = 3;

		Series s8 = new Series();
		s8.seriesId = 8;
		s8.seriesName = "Loki";
		s8.genre = "Superhero";
		s8.seasons = 2;

		Series s9 = new Series();
		s9.seriesId = 9;
		s9.seriesName = "Narcos";
		s9.genre = "Crime";
		s9.seasons = 3;

		Series s10 = new Series();
		s10.seriesId = 10;
		s10.seriesName = "Peaky Blinders";
		s10.genre = "Drama";
		s10.seasons = 6;

		Series s11 = new Series();
		s11.seriesId = 11;
		s11.seriesName = "Sherlock";
		s11.genre = "Mystery";
		s11.seasons = 4;

		Series s12 = new Series();
		s12.seriesId = 12;
		s12.seriesName = "Lucifer";
		s12.genre = "Fantasy";
		s12.seasons = 6;

		Series s13 = new Series();
		s13.seriesId = 13;
		s13.seriesName = "The Boys";
		s13.genre = "Action";
		s13.seasons = 3;

		Series s14 = new Series();
		s14.seriesId = 14;
		s14.seriesName = "Wednesday";
		s14.genre = "Comedy";
		s14.seasons = 1;

		Series s15 = new Series();
		s15.seriesId = 15;
		s15.seriesName = "Vikings";
		s15.genre = "History";
		s15.seasons = 6;

		Series s16 = new Series();
		s16.seriesId = 16;
		s16.seriesName = "House of the Dragon";
		s16.genre = "Fantasy";
		s16.seasons = 1;

		Series s17 = new Series();
		s17.seriesId = 17;
		s17.seriesName = "Manifest";
		s17.genre = "Sci-Fi";
		s17.seasons = 4;

		Series s18 = new Series();
		s18.seriesId = 18;
		s18.seriesName = "Squid Game";
		s18.genre = "Thriller";
		s18.seasons = 1;

		Series s19 = new Series();
		s19.seriesId = 19;
		s19.seriesName = "Black Mirror";
		s19.genre = "Sci-Fi";
		s19.seasons = 5;

		Series s20 = new Series();
		s20.seriesId = 20;
		s20.seriesName = "Prison Break";
		s20.genre = "Action";
		s20.seasons = 5;

        
        Episode e1 = new Episode();
        e1.episodeId = 1;
        e1.episodeTitle = "The Vanishing of Will";
        e1.duration = 50;
        e1.rating = 8.5;
        e1.language = "English";

        Episode e2 = new Episode();
        e2.episodeId = 2;
        e2.episodeTitle = "The Plan";
        e2.duration = 45;
        e2.rating = 8.7;
        e2.language = "Spanish";

        Episode e3 = new Episode();
        e3.episodeId = 3;
        e3.episodeTitle = "Cat's in the Bag";
        e3.duration = 47;
        e3.rating = 9.0;
        e3.language = "English";

        Episode e4 = new Episode();
        e4.episodeId = 4;
        e4.episodeTitle = "Winter Is Coming";
        e4.duration = 60;
        e4.rating = 9.2;
        e4.language = "English";

        Episode e5 = new Episode();
        e5.episodeId = 5;
        e5.episodeTitle = "Secrets";
        e5.duration = 52;
        e5.rating = 8.8;
        e5.language = "English";
		
				Episode e6 = new Episode();
		e6.episodeId = 6;
		e6.episodeTitle = "The One with Ross's Wedding";
		e6.duration = 44;
		e6.rating = 8.9;
		e6.language = "English";

		Episode e7 = new Episode();
		e7.episodeId = 7;
		e7.episodeTitle = "A Grain of Truth";
		e7.duration = 60;
		e7.rating = 8.2;
		e7.language = "English";

		Episode e8 = new Episode();
		e8.episodeId = 8;
		e8.episodeTitle = "Glorious Purpose";
		e8.duration = 52;
		e8.rating = 8.5;
		e8.language = "English";

		Episode e9 = new Episode();
		e9.episodeId = 9;
		e9.episodeTitle = "The Kingpin Strategy";
		e9.duration = 49;
		e9.rating = 8.4;
		e9.language = "English";

		Episode e10 = new Episode();
		e10.episodeId = 10;
		e10.episodeTitle = "Episode 1";
		e10.duration = 58;
		e10.rating = 8.8;
		e10.language = "English";

		Episode e11 = new Episode();
		e11.episodeId = 11;
		e11.episodeTitle = "A Study in Pink";
		e11.duration = 90;
		e11.rating = 9.1;
		e11.language = "English";

		Episode e12 = new Episode();
		e12.episodeId = 12;
		e12.episodeTitle = "Pilot";
		e12.duration = 45;
		e12.rating = 8.3;
		e12.language = "English";

		Episode e13 = new Episode();
		e13.episodeId = 13;
		e13.episodeTitle = "The Name of the Game";
		e13.duration = 60;
		e13.rating = 8.7;
		e13.language = "English";

		Episode e14 = new Episode();
		e14.episodeId = 14;
		e14.episodeTitle = "Wednesday's Child";
		e14.duration = 50;
		e14.rating = 8.6;
		e14.language = "English";

		Episode e15 = new Episode();
		e15.episodeId = 15;
		e15.episodeTitle = "Rites of Passage";
		e15.duration = 44;
		e15.rating = 8.5;
		e15.language = "English";

		Episode e16 = new Episode();
		e16.episodeId = 16;
		e16.episodeTitle = "The Heirs of the Dragon";
		e16.duration = 66;
		e16.rating = 9.0;
		e16.language = "English";

		Episode e17 = new Episode();
		e17.episodeId = 17;
		e17.episodeTitle = "Pilot";
		e17.duration = 43;
		e17.rating = 8.1;
		e17.language = "English";

		Episode e18 = new Episode();
		e18.episodeId = 18;
		e18.episodeTitle = "Red Light, Green Light";
		e18.duration = 60;
		e18.rating = 8.0;
		e18.language = "Korean";

		Episode e19 = new Episode();
		e19.episodeId = 19;
		e19.episodeTitle = "The National Anthem";
		e19.duration = 44;
		e19.rating = 7.8;
		e19.language = "English";

		Episode e20 = new Episode();
		e20.episodeId = 20;
		e20.episodeTitle = "Pilot";
		e20.duration = 45;
		e20.rating = 8.6;
		e20.language = "English";


        s1.episode = e1;
        s1.getSeriesDetails();

        s2.episode = e2;
        s2.getSeriesDetails();

        s3.episode = e3;
        s3.getSeriesDetails();

        s4.episode = e4;
        s4.getSeriesDetails();

        s5.episode = e5;
        s5.getSeriesDetails();
		
		s6.episode = e6;
		s6.getSeriesDetails();

		s7.episode = e7;
		s7.getSeriesDetails();

		s8.episode = e8;
		s8.getSeriesDetails();

		s9.episode = e9;
		s9.getSeriesDetails();

		s10.episode = e10;
		s10.getSeriesDetails();

		s11.episode = e11;
		s11.getSeriesDetails();

		s12.episode = e12;
		s12.getSeriesDetails();

		s13.episode = e13;
		s13.getSeriesDetails();

		s14.episode = e14;
		s14.getSeriesDetails();

		s15.episode = e15;
		s15.getSeriesDetails();

		s16.episode = e16;
		s16.getSeriesDetails();

		s17.episode = e17;
		s17.getSeriesDetails();

		s18.episode = e18;
		s18.getSeriesDetails();

		s19.episode = e19;
		s19.getSeriesDetails();

		s20.episode = e20;
		s20.getSeriesDetails();

        
    }
}