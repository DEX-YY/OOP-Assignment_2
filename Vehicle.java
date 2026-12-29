public abstract class Vehicle {
    protected String brand;
    private int year;
    protected final Engine engine = new Engine();
    private Driver driver;                        

    public Vehicle(String brand, int year) {
        this.brand = (brand != null) ? brand : "Unknown";
        this.year = year;
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Brand: " + brand + ", year: " + year);
        System.out.println("Engine: " + (engine.isRunning() ? "on" : "off"));
    }

    void setDriver(Driver driver) {
        this.driver = driver;
    }

    void displayAssignedDriver() {
        if (driver != null) {
            driver.displayDriverInfo();
        } else {
            System.out.println("Driver: not assigned");
        }
    }
}
