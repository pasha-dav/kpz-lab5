import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Task3 {
    public static void run(Scanner in) {
        Map<String, Double> products = new HashMap<>();
        try {
            Scanner file = new Scanner(new File("data/products.txt"));
            while (file.hasNextLine()) {
                String line = file.nextLine();
                if (line.isEmpty()) {
                    continue;
                }
                String[] parts = line.split(";");
                products.put(parts[0], Double.parseDouble(parts[1]));
            }
            file.close();
        } catch (FileNotFoundException e) {
            System.out.println("Файл не знайдено: " + e.getMessage());
            return;
        }

        System.out.println("Ціна молока: " + products.getOrDefault("Молоко", 0.0));

        products.put("Чай", 85.0);
        if (products.containsKey("Хліб")) {
            products.put("Хліб", 32.5);
        }
        products.remove("Сіль");

        System.out.print("Введіть поріг T: ");
        double t = Double.parseDouble(in.nextLine().trim().replace(",", "."));

        Map<String, Double> bigger = new HashMap<>();
        Map<String, Double> smaller = new HashMap<>();
        for (String key : products.keySet()) {
            double value = products.get(key);
            if (value >= t) {
                bigger.put(key, value);
            } else {
                smaller.put(key, value);
            }
        }

        System.out.println("\nЗначення >= " + t + ":");
        printSorted(bigger);
        System.out.println("\nЗначення < " + t + ":");
        printSorted(smaller);
    }

    private static void printSorted(Map<String, Double> map) {
        List<Map.Entry<String, Double>> entries = new ArrayList<>(map.entrySet());
        entries.sort((a, b) -> Double.compare(b.getValue(), a.getValue()));
        for (Map.Entry<String, Double> entry : entries) {
            System.out.println(entry.getKey() + " - " + entry.getValue());
        }
    }
}
