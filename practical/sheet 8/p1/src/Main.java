class Vehicle {
    private String brand;
    private String model;
    private int year;


    public Vehicle(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }


    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }
    public double calculateRentalPrice(int days) {
        return days * 500;
    }

    public double calculateRentalPrice(int days, double discount) {
        double total = calculateRentalPrice(days);
        return total - (total * discount / 100);
    }

    public void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
    }

    @Override
    public String toString() {
        return "Brand: " + brand +
                ", Model: " + model +
                ", Year: " + year;
    }
}


class Car extends Vehicle {
    private int numberOfDoors;

    public Car(String brand, String model, int year,
               int numberOfDoors) {
        super(brand, model, year);
        this.numberOfDoors = numberOfDoors;
    }


    @Override
    public double calculateRentalPrice(int days) {
        return days * 700;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Number of Doors: " + numberOfDoors);
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Number of Doors: " + numberOfDoors;
    }
}


class Motorcycle extends Vehicle {
    private int engineCapacity;

    public Motorcycle(String brand, String model, int year,
                      int engineCapacity) {
        super(brand, model, year);
        this.engineCapacity = engineCapacity;
    }


    @Override
    public double calculateRentalPrice(int days) {
        return days * 300;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Engine Capacity: " +
                engineCapacity + " CC");
    }

    @Override
    public String toString() {
        return super.toString() +
                ", Engine Capacity: " + engineCapacity + " CC";
    }
}

public class Main {
    public static void main(String[] args) {


        Car car = new Car("Toyota", "Corolla", 2024, 4);

        Motorcycle motorcycle =
                new Motorcycle("Honda", "CBR", 2023, 600);


        System.out.println(" Car Details ");
        car.displayDetails();

        System.out.println("\n Motorcycle Details ");
        motorcycle.displayDetails();


        System.out.println("\n Rental Prices ");

        System.out.println("Car Rental Price: " +
                car.calculateRentalPrice(3));

        System.out.println("Motorcycle Rental Price: " +
                motorcycle.calculateRentalPrice(3));


        System.out.println("\nDiscounted Prices");

        System.out.println("Car Price after Discount: " +
                car.calculateRentalPrice(3, 10));

        System.out.println("Motorcycle Price after Discount: " +
                motorcycle.calculateRentalPrice(3, 10));


        System.out.println("\nObject Information");

        System.out.println(car);
        System.out.println(motorcycle);
    }
}