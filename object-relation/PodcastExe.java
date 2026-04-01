class PodcastExe
{
    public static void main(String[] args)
    {
        
        Podcast p1 = new Podcast();
        p1.podcastId = 1;
        p1.podcastName = "Tech Talks";
        p1.hostName = "Ankit";
        p1.category = "Technology";
        p1.totalEpisodes = 100;

        Podcast p2 = new Podcast();
        p2.podcastId = 2;
        p2.podcastName = "Startup Stories";
        p2.hostName = "Riya";
        p2.category = "Business";
        p2.totalEpisodes = 80;

        Podcast p3 = new Podcast();
        p3.podcastId = 3;
        p3.podcastName = "Health Hub";
        p3.hostName = "Neha";
        p3.category = "Health";
        p3.totalEpisodes = 60;

        Podcast p4 = new Podcast();
        p4.podcastId = 4;
        p4.podcastName = "Finance Guru";
        p4.hostName = "Rahul";
        p4.category = "Finance";
        p4.totalEpisodes = 120;

        Podcast p5 = new Podcast();
        p5.podcastId = 5;
        p5.podcastName = "Mind Matters";
        p5.hostName = "Sneha";
        p5.category = "Psychology";
        p5.totalEpisodes = 75;
		
		Podcast p6 = new Podcast();
		p6.podcastId = 6;
		p6.podcastName = "AI Insights";
		p6.hostName = "Kiran";
		p6.category = "Technology";
		p6.totalEpisodes = 90;

		Podcast p7 = new Podcast();
		p7.podcastId = 7;
		p7.podcastName = "Career Talks";
		p7.hostName = "Meena";
		p7.category = "Education";
		p7.totalEpisodes = 70;

		Podcast p8 = new Podcast();
		p8.podcastId = 8;
		p8.podcastName = "Fitness Freak";
		p8.hostName = "Arjun";
		p8.category = "Health";
		p8.totalEpisodes = 55;

		Podcast p9 = new Podcast();
		p9.podcastId = 9;
		p9.podcastName = "Movie Mania";
		p9.hostName = "Karthik";
		p9.category = "Entertainment";
		p9.totalEpisodes = 120;

		Podcast p10 = new Podcast();
		p10.podcastId = 10;
		p10.podcastName = "Stock Market Today";
		p10.hostName = "Priya";
		p10.category = "Finance";
		p10.totalEpisodes = 150;

		Podcast p11 = new Podcast();
		p11.podcastId = 11;
		p11.podcastName = "History Talks";
		p11.hostName = "Ramesh";
		p11.category = "History";
		p11.totalEpisodes = 65;

		Podcast p12 = new Podcast();
		p12.podcastId = 12;
		p12.podcastName = "Science World";
		p12.hostName = "Divya";
		p12.category = "Science";
		p12.totalEpisodes = 80;

		Podcast p13 = new Podcast();
		p13.podcastId = 13;
		p13.podcastName = "Startup India";
		p13.hostName = "Amit";
		p13.category = "Business";
		p13.totalEpisodes = 95;

		Podcast p14 = new Podcast();
		p14.podcastId = 14;
		p14.podcastName = "Spiritual Talks";
		p14.hostName = "Anand";
		p14.category = "Spiritual";
		p14.totalEpisodes = 110;

		Podcast p15 = new Podcast();
		p15.podcastId = 15;
		p15.podcastName = "Coding Bytes";
		p15.hostName = "Nikhil";
		p15.category = "Technology";
		p15.totalEpisodes = 130;

		Podcast p16 = new Podcast();
		p16.podcastId = 16;
		p16.podcastName = "Travel Diaries";
		p16.hostName = "Sneha";
		p16.category = "Travel";
		p16.totalEpisodes = 60;

		Podcast p17 = new Podcast();
		p17.podcastId = 17;
		p17.podcastName = "Food Stories";
		p17.hostName = "Pooja";
		p17.category = "Food";
		p17.totalEpisodes = 75;

		Podcast p18 = new Podcast();
		p18.podcastId = 18;
		p18.podcastName = "Sports Arena";
		p18.hostName = "Ravi";
		p18.category = "Sports";
		p18.totalEpisodes = 140;

		Podcast p19 = new Podcast();
		p19.podcastId = 19;
		p19.podcastName = "Motivation Hub";
		p19.hostName = "Vikas";
		p19.category = "Motivation";
		p19.totalEpisodes = 85;

		Podcast p20 = new Podcast();
		p20.podcastId = 20;
		p20.podcastName = "Cyber Security Talks";
		p20.hostName = "Rahul";
		p20.category = "Technology";
		p20.totalEpisodes = 100;

        
        Guest g1 = new Guest();
        g1.guestId = 1;
        g1.guestName = "Elon Musk";
        g1.profession = "Entrepreneur";
        g1.age = 52;
        g1.country = "USA";

        Guest g2 = new Guest();
        g2.guestId = 2;
        g2.guestName = "Ratan Tata";
        g2.profession = "Industrialist";
        g2.age = 86;
        g2.country = "India";

        Guest g3 = new Guest();
        g3.guestId = 3;
        g3.guestName = "Dr. Devi Shetty";
        g3.profession = "Doctor";
        g3.age = 70;
        g3.country = "India";

        Guest g4 = new Guest();
        g4.guestId = 4;
        g4.guestName = "CA Rachana Ranade";
        g4.profession = "Finance Expert";
        g4.age = 38;
        g4.country = "India";

        Guest g5 = new Guest();
        g5.guestId = 5;
        g5.guestName = "Sadhguru";
        g5.profession = "Spiritual Leader";
        g5.age = 66;
        g5.country = "India";
		
		Guest g6 = new Guest();
		g6.guestId = 6;
		g6.guestName = "Sundar Pichai";
		g6.profession = "CEO";
		g6.age = 51;
		g6.country = "USA";

		Guest g7 = new Guest();
		g7.guestId = 7;
		g7.guestName = "Narayana Murthy";
		g7.profession = "Entrepreneur";
		g7.age = 78;
		g7.country = "India";

		Guest g8 = new Guest();
		g8.guestId = 8;
		g8.guestName = "Virat Kohli";
		g8.profession = "Cricketer";
		g8.age = 35;
		g8.country = "India";

		Guest g9 = new Guest();
		g9.guestId = 9;
		g9.guestName = "Rajinikanth";
		g9.profession = "Actor";
		g9.age = 73;
		g9.country = "India";

		Guest g10 = new Guest();
		g10.guestId = 10;
		g10.guestName = "Rakesh Jhunjhunwala";
		g10.profession = "Investor";
		g10.age = 62;
		g10.country = "India";

		Guest g11 = new Guest();
		g11.guestId = 11;
		g11.guestName = "Romila Thapar";
		g11.profession = "Historian";
		g11.age = 92;
		g11.country = "India";

		Guest g12 = new Guest();
		g12.guestId = 12;
		g12.guestName = "APJ Abdul Kalam";
		g12.profession = "Scientist";
		g12.age = 83;
		g12.country = "India";

		Guest g13 = new Guest();
		g13.guestId = 13;
		g13.guestName = "Byju Raveendran";
		g13.profession = "Entrepreneur";
		g13.age = 44;
		g13.country = "India";

		Guest g14 = new Guest();
		g14.guestId = 14;
		g14.guestName = "Sri Sri Ravi Shankar";
		g14.profession = "Spiritual Leader";
		g14.age = 67;
		g14.country = "India";

		Guest g15 = new Guest();
		g15.guestId = 15;
		g15.guestName = "Guido van Rossum";
		g15.profession = "Programmer";
		g15.age = 68;
		g15.country = "Netherlands";

		Guest g16 = new Guest();
		g16.guestId = 16;
		g16.guestName = "Bear Grylls";
		g16.profession = "Adventurer";
		g16.age = 49;
		g16.country = "UK";

		Guest g17 = new Guest();
		g17.guestId = 17;
		g17.guestName = "Sanjeev Kapoor";
		g17.profession = "Chef";
		g17.age = 60;
		g17.country = "India";

		Guest g18 = new Guest();
		g18.guestId = 18;
		g18.guestName = "MS Dhoni";
		g18.profession = "Cricketer";
		g18.age = 42;
		g18.country = "India";

		Guest g19 = new Guest();
		g19.guestId = 19;
		g19.guestName = "Sandeep Maheshwari";
		g19.profession = "Motivational Speaker";
		g19.age = 43;
		g19.country = "India";

		Guest g20 = new Guest();
		g20.guestId = 20;
		g20.guestName = "Kevin Mitnick";
		g20.profession = "Cybersecurity Expert";
		g20.age = 59;
		g20.country = "USA";

        
        p1.guest = g1;
        p1.getPodcastDetails();

        p2.guest = g2;
        p2.getPodcastDetails();

        p3.guest = g3;
        p3.getPodcastDetails();

        p4.guest = g4;
        p4.getPodcastDetails();

        p5.guest = g5;
        p5.getPodcastDetails();
		
		p6.guest = g6;
		p6.getPodcastDetails();

		p7.guest = g7;
		p7.getPodcastDetails();

		p8.guest = g8;
		p8.getPodcastDetails();

		p9.guest = g9;
		p9.getPodcastDetails();

		p10.guest = g10;
		p10.getPodcastDetails();

		p11.guest = g11;
		p11.getPodcastDetails();

		p12.guest = g12;
		p12.getPodcastDetails();

		p13.guest = g13;
		p13.getPodcastDetails();

		p14.guest = g14;
		p14.getPodcastDetails();

		p15.guest = g15;
		p15.getPodcastDetails();

		p16.guest = g16;
		p16.getPodcastDetails();

		p17.guest = g17;
		p17.getPodcastDetails();

		p18.guest = g18;
		p18.getPodcastDetails();

		p19.guest = g19;
		p19.getPodcastDetails();

		p20.guest = g20;
		p20.getPodcastDetails();
    }
}