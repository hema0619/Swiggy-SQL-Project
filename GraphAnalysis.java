import java.util.*;

public class GraphAnalysis {

    public static void main(String[] args) {

        List<Restaurant> restaurants =
            DatasetReader.readDataset(
                "swiggy_restaurant_sample_dataset.csv"
            );

        System.out.println("SWIGGY RESTAURANT RATING GRAPH");
        System.out.println("--------------------------------");

        int[] ratingCount = new int[6];

        for (Restaurant r : restaurants) {
            int rating = (int) Math.round(r.rating);

            if (rating >= 1 && rating <= 5) {
                ratingCount[rating]++;
            }
        }

        for (int i = 1; i <= 5; i++) {

            System.out.print(i + " Star | ");

            for (int j = 0; j < ratingCount[i]; j++) {
                System.out.print("*");
            }

            System.out.println(" (" + ratingCount[i] + ")");
        }

        System.out.println("--------------------------------");
        System.out.println("Total Restaurants: "
            + restaurants.size());
    }
}
