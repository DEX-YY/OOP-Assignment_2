public class Main {
    public static void main(String[] args) {
        Vehicle car = new Car("Toyota", 2022, 4, "Petrol");
        Vehicle motorcycle = new Motorcycle("Yamaha", 2021, false);
        Vehicle truck = new Truck("Volvo", 2019, 18.5, 3);

        Driver aidar = new Driver("Aidar", "KZ-12345");
        Driver dana = new Driver("Dana", "KZ-67890");

        car.setDriver(aidar);
        motorcycle.setDriver(aidar);
        truck.setDriver(dana);

        Vehicle[] vehicles = {car, motorcycle, truck};

        for (Vehicle vehicle : vehicles) {
            if (vehicle == null) {
                continue;
            }
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();
            vehicle.displayAssignedDriver();
            System.out.println();
        }
    }
}
