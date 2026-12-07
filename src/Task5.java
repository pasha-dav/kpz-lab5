import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Task5 {
    record CarInfo(String model, double price, String country) {
    }

    public static void run() {
        List<Car> cars = CarData.getCars();
        List<Brand> brands = CarData.getBrands();

        Map<Integer, Long> count = cars.stream()
                .collect(Collectors.groupingBy(Car::getBrandId, Collectors.counting()));
        System.out.println("1. Кількість авто за брендом:");
        count.forEach((id, n) -> System.out.println("Бренд " + id + ": " + n));

        Map<Integer, Double> average = cars.stream()
                .collect(Collectors.groupingBy(Car::getBrandId, Collectors.averagingDouble(Car::getPrice)));
        System.out.println("\n2. Середня вартість:");
        average.forEach((id, price) -> System.out.printf("Бренд %d: %.2f%n", id, price));

        List<CarInfo> joined = cars.stream()
                .flatMap(c -> brands.stream()
                        .filter(b -> b.getId() == c.getBrandId())
                        .map(b -> new CarInfo(c.getModel(), c.getPrice(), b.getCountry())))
                .collect(Collectors.toList());
        System.out.println("\n3. Join:");
        joined.forEach(i -> System.out.println(i.model() + " - " + i.price() + " - " + i.country()));

        System.out.println("\n4. GroupJoin:");
        brands.forEach(b -> {
            List<String> brandModels = cars.stream()
                    .filter(c -> c.getBrandId() == b.getId())
                    .map(Car::getModel)
                    .collect(Collectors.toList());
            System.out.println(b.getName() + ": " + brandModels);
        });

        String all = cars.stream()
                .map(Car::getModel)
                .reduce((a, b) -> a + "-" + b)
                .orElse("");
        System.out.println("\n5. Всі моделі: " + all);
    }
}
