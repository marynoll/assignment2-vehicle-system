public abstract class Vehicle {
    private String brand;
    private int year;

    private Driver driver;

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
        this.driver = null;
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    public void displayInfo(){
        System.out.println("Brand: " + brand + " Year: " + year);
    }

    public void assignDriver(Driver driver) {
        this.driver = driver;
    }

    public Driver getDriver() {
        return this.driver;
    }

    public void displayDriverInfo() {
        if (driver != null) {
            driver.displayDriverInfo();
        }
        else {
            System.out.println("No drivers were assigned to this vehicle.");
        }
    }
}
