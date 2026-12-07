import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Task4 {
    public static void run() {
        List<Car> cars = CarData.getCars();

        List<Car> filtered = cars.stream()
                .filter(c -> c.getYear() >= 2018 && c.getPrice() <= 20000)
                .collect(Collectors.toList());
        System.out.println("1. Від 2018 року та до 20000:");
        filtered.forEach(System.out::println);

        List<String> models = filtered.stream()
                .sorted(Comparator.comparing(Car::getBrand)
                        .thenComparing(Car::getYear, Comparator.reverseOrder()))
                .map(Car::getModel)
                .collect(Collectors.toList());
        System.out.println("\n2. Моделі після сортування: " + models);

        List<Car> page = cars.stream()
                .skip(2)
                .limit(5)
                .collect(Collectors.toList());
        System.out.println("\n3. Пропустити 2, взяти 5:");
        page.forEach(System.out::println);

        Optional<Car> electric = cars.stream()
                .filter(c -> c.getFuelType().equals("Electric") && c.getMileage() < 50000)
                .findFirst();
        System.out.println("\n4. Перший електромобіль з пробігом < 50000:");
        if (electric.isPresent()) {
            System.out.println(electric.get());
        } else {
            System.out.println("Не знайдено");
        }

        Optional<Car> powerful = cars.stream()
                .max(Comparator.comparingInt(Car::getPower));
        System.out.println("\n5. Найпотужніше авто:");
        powerful.ifPresent(System.out::println);
    }
}
