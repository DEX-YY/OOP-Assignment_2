public class Car extends Vehicle {
    private int doors;
    private String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year);
        this.doors = doors;
        this.fuelType = (fuelType != null) ? fuelType : "Unknown";
    }

    @Override
    public void startEngine() {
        engine.start();
        System.out.println(brand + " car: engine started with a key");
    }

    @Override
    public void stopEngine() {
        engine.stop();
        System.out.println(brand + " car: engine stopped");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Doors: " + doors + ", fuel: " + fuelType);
    }
}
