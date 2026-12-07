public class Car {
    private String vin;
    private int brandId;
    private String brand;
    private String model;
    private double price;
    private int year;
    private String fuelType;
    private int mileage;
    private int warrantyMonths;
    private int power;

    public Car(String vin, int brandId, String brand, String model, double price, int year,
               String fuelType, int mileage, int warrantyMonths, int power) {
        this.vin = vin;
        this.brandId = brandId;
        this.brand = brand;
        this.model = model;
        this.price = price;
        this.year = year;
        this.fuelType = fuelType;
        this.mileage = mileage;
        this.warrantyMonths = warrantyMonths;
        this.power = power;
    }

    public String getVin() {
        return vin;
    }

    public int getBrandId() {
        return brandId;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public double getPrice() {
        return price;
    }

    public int getYear() {
        return year;
    }

    public String getFuelType() {
        return fuelType;
    }

    public int getMileage() {
        return mileage;
    }

    public int getWarrantyMonths() {
        return warrantyMonths;
    }

    public int getPower() {
        return power;
    }

    @Override
    public String toString() {
        return vin + " " + brand + " " + model + ", " + year + ", " + price + "$, " + fuelType
                + ", пробіг " + mileage + ", гарантія " + warrantyMonths + " міс, " + power + " к.с.";
    }
}
