import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        while (true) {
            System.out.println("\nОберіть завдання (1-5), 0 - вихід:");
            if (!in.hasNextLine()) {
                break;
            }
            String choice = in.nextLine().trim();
            switch (choice) {
                case "1":
                    Task1.run();
                    break;
                case "2":
                    Task2.run();
                    break;
                case "3":
                    Task3.run(in);
                    break;
                case "4":
                    Task4.run();
                    break;
                case "5":
                    Task5.run();
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Немає такого пункту");
            }
        }
    }
}
