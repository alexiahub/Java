package VehicleManagementSystem;

public class Demo {
    public static void main(String[] args) {
        Garage garage = new Garage(10);
        garage.add(new Car("BMW", 200, 4, "C1"));
        garage.add(new Car("Audi", 220, 2,"C2"));
        garage.add(new Motorcycle("Yamaha", 180, "M1", true));
        garage.add(new Truck("Volvo",140, "T2",7000));

        garage.rentById("C1");
        garage.rentById("M1");

        garage.printAvailable();
    }
}
