import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) {

        String file = "swiggy_restaurant_sample_dataset.csv";

        double totalRating = 0;
        int totalCost = 0;
        int totalDelivery = 0;
        int count = 0;

        String highestRestaurant = "";
        double highestRating = 0;

        String lowestRestaurant = "";
        double lowestRating = 5.0;

        try (BufferedReader br = new BufferedReader(
                new FileReader(file))) {

            String line;
            br.readLine(); // Skip column headings

            while ((line = br.readLine()) != null) {

                String[] data = line.split(
                    ",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)", -1);

                String name = data[1].replace("\"", "");

                double rating = Double.parseDouble(data[5]);
                int cost = Integer.parseInt(data[6]);
                int delivery = Integer.parseInt(data[7]);

                totalRating += rating;
                totalCost += cost;
                totalDelivery += delivery;
                count++;

                if (rating > highestRating) {
                    highestRating = rating;
                    highestRestaurant = name;
                }

                if (rating < lowestRating) {
                    lowestRating = rating;
                    lowestRestaurant = name;
                }
            }

            System.out.println("SWIGGY RESTAURANT ANALYSIS");
            System.out.println("-------------------------");

            System.out.println("Total Restaurants: " + count);

            System.out.printf("Average Rating: %.2f%n",
                    totalRating / count);

            System.out.println("Highest Rated: "
                    + highestRestaurant);

            System.out.println("Lowest Rated: "
                    + lowestRestaurant);

            System.out.printf("Average Cost: Rs. %.2f%n",
                    (double) totalCost / count);

            System.out.printf("Average Delivery: %.2f minutes%n",
                    (double) totalDelivery / count);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
