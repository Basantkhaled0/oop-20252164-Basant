public class Main {

    static class Vehicle {
        protected String brand;

        public Vehicle(String brand) {
            this.brand = brand;
        }

        protected String getSpecs() {
            return "Brand: " + brand;
        }
    }

    static class Car extends Vehicle {
        private int numDoors;

        public Car(String brand, int numDoors) {
            super(brand);
            this.numDoors = numDoors;
        }

        public int getNumDoors() {
            return numDoors;
        }

        @Override
        public String getSpecs() {
            return super.getSpecs() + ", Doors: " + numDoors;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Car)) return false;
            Car other = (Car) o;
            return brand.equals(other.brand) && numDoors == other.numDoors;
        }
    }

    static class Bicycle extends Vehicle {
        private boolean hasBasket;

        public Bicycle(String brand, boolean hasBasket) {
            super(brand);
            this.hasBasket = hasBasket;
        }

        public boolean isHasBasket() {
            return hasBasket;
        }

        @Override
        public String getSpecs() {
            return super.getSpecs() + ", Has basket: " + hasBasket;
        }
    }

    public static void inspectVehicle(Vehicle v) {
        System.out.println("Specs: " + v.getSpecs());

        if (v instanceof Car) {
            Car c = (Car) v;
            System.out.println("This is a Car with " + c.getNumDoors() + " doors");
        } else if (v instanceof Bicycle) {
            Bicycle b = (Bicycle) v;
            System.out.println("This is a Bicycle, basket: " + b.isHasBasket());
        } else {
            System.out.println("Unknown vehicle type");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Car car1 = new Car("Toyota", 4);
        Car car2 = new Car("Toyota", 4);
        Bicycle bike = new Bicycle("Trek", true);
        Vehicle generic = new Vehicle("Unknown");

        inspectVehicle(car1);
        inspectVehicle(bike);
        inspectVehicle(generic);

        // 5. == vs equals()
        System.out.println("car1 == car2      : " + (car1 == car2));
        System.out.println("car1.equals(car2) : " + car1.equals(car2));
        System.out.println("car1 == car1      : " + (car1 == car1));
    }
}