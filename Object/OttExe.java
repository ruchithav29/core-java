class OttExe
{
    public static void main(String[] args)
    {
        OttPlatform ott1 = new OttPlatform();
        ott1.platformId = 1;
        ott1.platformName = "Netflix";
        ott1.platformType = "Premium";
        ott1.monthlyPrice = 799;

        OttPlatform ott2 = new OttPlatform();
        ott2.platformId = 2;
        ott2.platformName = "Amazon Prime";
        ott2.platformType = "Standard";
        ott2.monthlyPrice = 299;

        OttPlatform ott3 = new OttPlatform();
        ott3.platformId = 3;
        ott3.platformName = "Disney+ Hotstar";
        ott3.platformType = "Premium";
        ott3.monthlyPrice = 499;

        OttPlatform ott4 = new OttPlatform();
        ott4.platformId = 4;
        ott4.platformName = "Zee5";
        ott4.platformType = "Basic";
        ott4.monthlyPrice = 199;

        OttPlatform ott5 = new OttPlatform();
        ott5.platformId = 5;
        ott5.platformName = "Sony LIV";
        ott5.platformType = "Standard";
        ott5.monthlyPrice = 299;
		
		OttPlatform ott6 = new OttPlatform();
		ott6.platformId = 6;
		ott6.platformName = "Voot";
		ott6.platformType = "Basic";
		ott6.monthlyPrice = 199;

		OttPlatform ott7 = new OttPlatform();
		ott7.platformId = 7;
		ott7.platformName = "MX Player";
		ott7.platformType = "Free";
		ott7.monthlyPrice = 0;

		OttPlatform ott8 = new OttPlatform();
		ott8.platformId = 8;
		ott8.platformName = "Apple TV+";
		ott8.platformType = "Premium";
		ott8.monthlyPrice = 499;

		OttPlatform ott9 = new OttPlatform();
		ott9.platformId = 9;
		ott9.platformName = "ALTBalaji";
		ott9.platformType = "Basic";
		ott9.monthlyPrice = 149;

		OttPlatform ott10 = new OttPlatform();
		ott10.platformId = 10;
		ott10.platformName = "Sun NXT";
		ott10.platformType = "Standard";
		ott10.monthlyPrice = 199;

		OttPlatform ott11 = new OttPlatform();
		ott11.platformId = 11;
		ott11.platformName = "Eros Now";
		ott11.platformType = "Basic";
		ott11.monthlyPrice = 99;

		OttPlatform ott12 = new OttPlatform();
		ott12.platformId = 12;
		ott12.platformName = "Aha";
		ott12.platformType = "Regional";
		ott12.monthlyPrice = 299;

		OttPlatform ott13 = new OttPlatform();
		ott13.platformId = 13;
		ott13.platformName = "Hoichoi";
		ott13.platformType = "Regional";
		ott13.monthlyPrice = 299;

		OttPlatform ott14 = new OttPlatform();
		ott14.platformId = 14;
		ott14.platformName = "Discovery+";
		ott14.platformType = "Documentary";
		ott14.monthlyPrice = 199;

		OttPlatform ott15 = new OttPlatform();
		ott15.platformId = 15;
		ott15.platformName = "JioCinema";
		ott15.platformType = "Freemium";
		ott15.monthlyPrice = 0;

		OttPlatform ott16 = new OttPlatform();
		ott16.platformId = 16;
		ott16.platformName = "Lionsgate Play";
		ott16.platformType = "Premium";
		ott16.monthlyPrice = 399;

		OttPlatform ott17 = new OttPlatform();
		ott17.platformId = 17;
		ott17.platformName = "Peacock";
		ott17.platformType = "Premium";
		ott17.monthlyPrice = 499;

		OttPlatform ott18 = new OttPlatform();
		ott18.platformId = 18;
		ott18.platformName = "Hulu";
		ott18.platformType = "Premium";
		ott18.monthlyPrice = 599;

		OttPlatform ott19 = new OttPlatform();
		ott19.platformId = 19;
		ott19.platformName = "Paramount+";
		ott19.platformType = "Premium";
		ott19.monthlyPrice = 499;

		OttPlatform ott20 = new OttPlatform();
		ott20.platformId = 20;
		ott20.platformName = "Crunchyroll";
		ott20.platformType = "Anime";
		ott20.monthlyPrice = 299;

        Subscription sub1 = new Subscription();
        sub1.subId = 1;
        sub1.planType = "Mobile";
        sub1.duration = 1;
        sub1.isHD = false;
        sub1.screens = 1;

        Subscription sub2 = new Subscription();
        sub2.subId = 2;
        sub2.planType = "Basic";
        sub2.duration = 3;
        sub2.isHD = true;
        sub2.screens = 1;

        Subscription sub3 = new Subscription();
        sub3.subId = 3;
        sub3.planType = "Standard";
        sub3.duration = 6;
        sub3.isHD = true;
        sub3.screens = 2;

        Subscription sub4 = new Subscription();
        sub4.subId = 4;
        sub4.planType = "Premium";
        sub4.duration = 12;
        sub4.isHD = true;
        sub4.screens = 4;

        Subscription sub5 = new Subscription();
        sub5.subId = 5;
        sub5.planType = "Family";
        sub5.duration = 12;
        sub5.isHD = true;
        sub5.screens = 5;
		
		Subscription sub6 = new Subscription();
		sub6.subId = 6;
		sub6.planType = "Mobile";
		sub6.duration = 1;
		sub6.isHD = false;
		sub6.screens = 1;

		Subscription sub7 = new Subscription();
		sub7.subId = 7;
		sub7.planType = "Basic";
		sub7.duration = 3;
		sub7.isHD = true;
		sub7.screens = 1;

		Subscription sub8 = new Subscription();
		sub8.subId = 8;
		sub8.planType = "Standard";
		sub8.duration = 6;
		sub8.isHD = true;
		sub8.screens = 2;

		Subscription sub9 = new Subscription();
		sub9.subId = 9;
		sub9.planType = "Premium";
		sub9.duration = 12;
		sub9.isHD = true;
		sub9.screens = 4;

		Subscription sub10 = new Subscription();
		sub10.subId = 10;
		sub10.planType = "Family";
		sub10.duration = 12;
		sub10.isHD = true;
		sub10.screens = 5;

		Subscription sub11 = new Subscription();
		sub11.subId = 11;
		sub11.planType = "Mobile";
		sub11.duration = 2;
		sub11.isHD = false;
		sub11.screens = 1;

		Subscription sub12 = new Subscription();
		sub12.subId = 12;
		sub12.planType = "Basic";
		sub12.duration = 4;
		sub12.isHD = true;
		sub12.screens = 1;

		Subscription sub13 = new Subscription();
		sub13.subId = 13;
		sub13.planType = "Standard";
		sub13.duration = 6;
		sub13.isHD = true;
		sub13.screens = 2;

		Subscription sub14 = new Subscription();
		sub14.subId = 14;
		sub14.planType = "Premium";
		sub14.duration = 12;
		sub14.isHD = true;
		sub14.screens = 4;

		Subscription sub15 = new Subscription();
		sub15.subId = 15;
		sub15.planType = "Family";
		sub15.duration = 12;
		sub15.isHD = true;
		sub15.screens = 6;

		Subscription sub16 = new Subscription();
		sub16.subId = 16;
		sub16.planType = "Mobile";
		sub16.duration = 1;
		sub16.isHD = false;
		sub16.screens = 1;

		Subscription sub17 = new Subscription();
		sub17.subId = 17;
		sub17.planType = "Basic";
		sub17.duration = 3;
		sub17.isHD = true;
		sub17.screens = 1;

		Subscription sub18 = new Subscription();
		sub18.subId = 18;
		sub18.planType = "Standard";
		sub18.duration = 6;
		sub18.isHD = true;
		sub18.screens = 2;

		Subscription sub19 = new Subscription();
		sub19.subId = 19;
		sub19.planType = "Premium";
		sub19.duration = 12;
		sub19.isHD = true;
		sub19.screens = 4;

		Subscription sub20 = new Subscription();
		sub20.subId = 20;
		sub20.planType = "Family";
		sub20.duration = 12;
		sub20.isHD = true;
		sub20.screens = 5;

        ott1.subscription = sub1;
        ott1.getPlatformDetails();

        ott2.subscription = sub2;
        ott2.getPlatformDetails();

        ott3.subscription = sub3;
        ott3.getPlatformDetails();

        ott4.subscription = sub4;
        ott4.getPlatformDetails();

        ott5.subscription = sub5;
        ott5.getPlatformDetails();
		
		ott6.subscription = sub6;
		ott6.getPlatformDetails();

		ott7.subscription = sub7;
		ott7.getPlatformDetails();

		ott8.subscription = sub8;
		ott8.getPlatformDetails();

		ott9.subscription = sub9;
		ott9.getPlatformDetails();

		ott10.subscription = sub10;
		ott10.getPlatformDetails();

		ott11.subscription = sub11;
		ott11.getPlatformDetails();

		ott12.subscription = sub12;
		ott12.getPlatformDetails();

		ott13.subscription = sub13;
		ott13.getPlatformDetails();

		ott14.subscription = sub14;
		ott14.getPlatformDetails();

		ott15.subscription = sub15;
		ott15.getPlatformDetails();

		ott16.subscription = sub16;
		ott16.getPlatformDetails();

		ott17.subscription = sub17;
		ott17.getPlatformDetails();

		ott18.subscription = sub18;
		ott18.getPlatformDetails();

		ott19.subscription = sub19;
		ott19.getPlatformDetails();

		ott20.subscription = sub20;
		ott20.getPlatformDetails();
    }
}