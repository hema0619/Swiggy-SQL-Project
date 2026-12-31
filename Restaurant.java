public class Restaurant {

    int restaurantId;
    String restaurantName;
    String city;
    String area;
    String cuisine;
    double rating;
    int costForTwo;
    int deliveryTime;

    public Restaurant(int id, String name,
            String city, String area,
            String cuisine, double rating,
            int cost, int delivery) {

        this.restaurantId = id;
        this.restaurantName = name;
        this.city = city;
        this.area = area;
        this.cuisine = cuisine;
        this.rating = rating;
        this.costForTwo = cost;
        this.deliveryTime = delivery;
    }

    public void displayRestaurant() {

        System.out.println("Restaurant: " + restaurantName);
        System.out.println("City: " + city);
        System.out.println("Area: " + area);
        System.out.println("Cuisine: " + cuisine);
        System.out.println("Rating: " + rating);
        System.out.println("Cost for Two: Rs." + costForTwo);
        System.out.println("Delivery Time: "
                + deliveryTime + " minutes");

        System.out.println("-----------------------");
    }
}
