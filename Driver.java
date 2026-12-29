public class Driver {
    private String name;
    private String licenseNumber;

    public Driver(String name, String licenseNumber) {
        this.name = name;
        this.licenseNumber = licenseNumber;
    }

    public void displayDriverInfo() {
        String safeName = (name != null) ? name : "Unknown";
        String safeLicense = (licenseNumber != null) ? licenseNumber : "Unknown";
        System.out.println("Driver: " + safeName + ", license: " + safeLicense);
    }
}
