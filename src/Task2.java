import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Task2 {
    public static void run() {
        try {
            List<Integer> list = new ArrayList<>();
            Scanner file = new Scanner(new File("data/numbers.txt"));
            while (file.hasNextInt()) {
                list.add(file.nextInt());
            }
            file.close();
            System.out.println("Початковий список: " + list);

            List<Integer> negative = new ArrayList<>();
            for (int i = 0; i < list.size(); i++) {
                if (list.get(i) < 0) {
                    negative.add(list.get(i));
                    list.remove(i);
                    i--;
                }
            }
            for (int i = negative.size() - 1; i >= 0; i--) {
                list.add(negative.get(i));
            }
            System.out.println("Результат: " + list);

            PrintWriter writer = new PrintWriter("data/numbers_result.txt");
            for (int i = 0; i < list.size(); i++) {
                writer.print(list.get(i) + " ");
                if ((i + 1) % 5 == 0) {
                    writer.println();
                }
            }
            writer.close();
            System.out.println("Записано у data/numbers_result.txt");
        } catch (FileNotFoundException e) {
            System.out.println("Файл не знайдено: " + e.getMessage());
        }
    }
}
