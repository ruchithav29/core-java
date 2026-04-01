class Restaurant
{
    int restaurantId;
    String restaurantName;
    String location;
    String cuisineType;
    int rating;
    Chef chef;

    public void getRestaurantDetails()
    {
        System.out.println("\nRestaurant Details:");
        System.out.println("Restaurant Id: " + restaurantId);
        System.out.println("Restaurant Name: " + restaurantName);
        System.out.println("Location: " + location);
        System.out.println("Cuisine Type: " + cuisineType);
        System.out.println("Rating: " + rating);

        chef.getChefDetails();
    }
}