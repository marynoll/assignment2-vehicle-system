public abstract class Main{
    public static void main(String[] args) {
        Car car = new Car("Toyota", 2022, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Honda", 2020, true);
        Truck truck = new Truck("Ford", 2015, 7.5, 5);

        Driver d1 = new Driver("Will Byers", "123456789");
        Driver d2 = new Driver("Steve Harrington", "987654321");
        Driver d3 = new Driver("Jane Hopper", "1111111111");

        car.assignDriver(d1);
        motorcycle.assignDriver(d2);
        truck.assignDriver(d3);

        Vehicle[] vehicles = new Vehicle[3];
        vehicles[0] = car;
        vehicles[1] = motorcycle;
        vehicles[2] = truck;

        for (int i = 0; i < vehicles.length; i++) {
            vehicles[i].startEngine();
            System.out.println();
            vehicles[i].displayInfo();
            System.out.println("Assigned Driver:");
            vehicles[i].displayDriverInfo();
            vehicles[i].stopEngine();
            System.out.println();
        }
    }
}
