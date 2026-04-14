class Bangalore
{
    int cityId;
    String cityName;
    String state;
    int population;
    MallOfAsia mall;

    public void getCityDetails()
    {
        System.out.println("\nCity Details:");
        System.out.println("City Id: " + cityId);
        System.out.println("City Name: " + cityName);
        System.out.println("State: " + state);
        System.out.println("Population: " + population);

        mall.getMallDetails();
    }
}