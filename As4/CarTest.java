package As4;

class Car {
    private String brand;
    private String model;
    private int year;
    private Car(CarBuilder builder) {
        this.brand = builder.brand;
        this.model = builder.model;
        this.year = builder.year;
    }
    public String toString() {
        return "Car{brand='" + brand + "', model='" + model + "', year=" + year + "}";
    }
    static class CarBuilder {
        private String brand;
        private String model;
        private int year;
        public CarBuilder setBrand(String brand) {
            this.brand = brand;
            return this;
        }
        public CarBuilder setModel(String model) {
            this.model = model;
            return this;
        }
        public CarBuilder setYear(int year) {
            this.year = year;
            return this;
        }
        public Car build() {
            if (brand == null || brand.isEmpty()) {
                throw new IllegalArgumentException("Brand cannot be null or empty");
            }
            if (year <= 1900) {
                throw new IllegalArgumentException("Year must be > 1900");
            }
            return new Car(this);
        }
    }
}
public class CarTest {
    public static void main(String[] args) {
        try {
            Car car1 = new Car.CarBuilder()
                    .setBrand("Toyota")
                    .setModel("Camry")
                    .setYear(2023)
                    .build();
            System.out.println(car1);
            Car car2 = new Car.CarBuilder()
                    .setModel("Unknown")
                    .setYear(1800)
                    .build();
            System.out.println(car2);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
