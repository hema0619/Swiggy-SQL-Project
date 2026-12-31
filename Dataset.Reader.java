import java.io.*;
import java.util.*;

public class DatasetReader {

    public static List<Restaurant> readDataset(String filename) {

        List<Restaurant> restaurants = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(
                new FileReader(filename))) {

            String line;
            br.readLine(); // Skip header

            while ((line = br.readLine()) != null) {

                String[] data = line.split(
                    ",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)", -1);

                int id = Integer.parseInt(data[0]);
                String name = data[1].replace("\"", "");
                String city = data[2].replace("\"", "");
                String area = data[3].replace("\"", "");
                String cuisine = data[4].replace("\"", "");

                double rating = Double.parseDouble(data[5]);
                int cost = Integer.parseInt(data[6]);
                int delivery = Integer.parseInt(data[7]);

                Restaurant r = new Restaurant(
                    id, name, city, area,
                    cuisine, rating, cost, delivery
                );

                restaurants.add(r);
            }

        } catch (Exception e) {
            System.out.println("Dataset Error: " + e.getMessage());
        }

        return restaurants;
    }
}
