public class Motorcycle extends Vehicle {
    private boolean hasSidecar;

    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hasSidecar = hasSidecar;
    }

    @Override
    public void startEngine() {
        engine.start();
        System.out.println(brand + " motorcycle: engine started with a button");
    }

    @Override
    public void stopEngine() {
        engine.stop();
        System.out.println(brand + " motorcycle: engine stopped");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Sidecar: " + (hasSidecar ? "yes" : "no"));
    }
}
