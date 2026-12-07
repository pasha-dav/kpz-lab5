import java.util.ArrayList;
import java.util.List;

public class CarData {
    public static List<Car> getCars() {
        List<Car> cars = new ArrayList<>();
        cars.add(new Car("VIN001", 1, "Toyota", "Corolla", 18500, 2019, "Petrol", 62000, 0, 132));
        cars.add(new Car("VIN002", 1, "Toyota", "Camry", 27000, 2021, "Hybrid", 35000, 24, 218));
        cars.add(new Car("VIN003", 2, "Tesla", "Model 3", 29900, 2022, "Electric", 28000, 36, 283));
        cars.add(new Car("VIN004", 3, "Volkswagen", "Golf", 14000, 2018, "Diesel", 110000, 0, 115));
        cars.add(new Car("VIN005", 4, "Nissan", "Leaf", 16500, 2019, "Electric", 45000, 12, 150));
        cars.add(new Car("VIN006", 3, "Volkswagen", "ID.4", 31000, 2023, "Electric", 15000, 48, 204));
        cars.add(new Car("VIN007", 1, "Toyota", "Yaris", 12500, 2020, "Petrol", 48000, 6, 100));
        cars.add(new Car("VIN008", 4, "Nissan", "Qashqai", 19800, 2020, "Petrol", 83000, 0, 140));
        cars.add(new Car("VIN009", 3, "Volkswagen", "Passat", 17500, 2019, "Diesel", 95000, 18, 150));
        cars.add(new Car("VIN010", 2, "Tesla", "Model S", 24000, 2017, "Electric", 130000, 0, 422));
        return cars;
    }

    public static List<Brand> getBrands() {
        List<Brand> brands = new ArrayList<>();
        brands.add(new Brand(1, "Toyota", "Японія"));
        brands.add(new Brand(2, "Tesla", "США"));
        brands.add(new Brand(3, "Volkswagen", "Німеччина"));
        brands.add(new Brand(4, "Nissan", "Японія"));
        brands.add(new Brand(5, "Renault", "Франція"));
        return brands;
    }
}
