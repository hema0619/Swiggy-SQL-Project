import java.util.*;

public class RestaurantAnalysis {

    public static void main(String[] args) {

        List<Restaurant> restaurants =
            DatasetReader.readDataset(
                "swiggy_restaurant_sample_dataset.csv"
            );

        if (restaurants.isEmpty()) {
            System.out.println("No restaurant data found!");
            return;
        }

        double totalRating = 0;
        double totalCost = 0;
        double totalDelivery = 0;

        Restaurant highest = restaurants.get(0);
        Restaurant lowest = restaurants.get(0);

        for (Restaurant r : restaurants) {

            totalRating += r.rating;
            totalCost += r.costForTwo;
            totalDelivery += r.deliveryTime;

            if (r.rating > highest.rating) {
                highest = r;
            }

            if (r.rating < lowest.rating) {
                lowest = r;
            }
        }

        int count = restaurants.size();

        System.out.println("\n===== SWIGGY RESTAURANT ANALYSIS =====");

        System.out.println("Total Restaurants: " + count);

        System.out.printf("Average Rating: %.2f%n",
            totalRating / count);

        System.out.printf("Average Cost for Two: Rs. %.2f%n",
            totalCost / count);

        System.out.printf("Average Delivery Time: %.2f minutes%n",
            totalDelivery / count);

        System.out.println("\nHighest Rated Restaurant:");
        highest.displayRestaurant();

        System.out.println("Lowest Rated Restaurant:");
        lowest.displayRestaurant();
    }
}
