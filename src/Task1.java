import java.util.List;

public class Task1 {
    public static void run() {
        StorageManager<Car> storage = new StorageManager<>();
        for (Car car : CarData.getCars()) {
            storage.add(car);
        }

        Car found = storage.find(c -> c.getVin().equals("VIN003"));
        if (found != null) {
            System.out.println("Знайдено за VIN: " + found);
        } else {
            System.out.println("Авто не знайдено");
        }

        System.out.println("\nЦіна <= 25000:");
        print(storage.filter(c -> c.getPrice() <= 25000));

        System.out.println("\nЕлектромобілі від 2019 року:");
        print(storage.filter(c -> c.getYear() >= 2019 && c.getFuelType().equals("Electric")));

        System.out.println("\nПробіг < 80000 або гарантія > 12 міс:");
        print(storage.filter(c -> c.getMileage() < 80000 || c.getWarrantyMonths() > 12));

        storage.remove(found);
        System.out.println("\nПісля видалення залишилось авто: " + storage.size());
    }

    private static void print(List<Car> cars) {
        for (Car car : cars) {
            System.out.println(car);
        }
    }
}
