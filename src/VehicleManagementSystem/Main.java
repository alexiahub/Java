package VehicleManagementSystem;

public class Main {
    public static void main(String[] args) {
        Vehicle array[] = new Vehicle[3];
        array[0] = new Car("Hyundai",130, 4, "1a00");
        array[1] = new Motorcycle("Yamaha",180,"2kas",false);
        array[2] = new Truck("Volvo",140,"3s09",2000);

        System.out.println("--- Apelez functia move pentru fiecare vehiclul din vector: ");
        for (Vehicle v : array) {
            v.move();
        }

        Car c1 = new Car("BMW", 200, 4, "1A");
        Car c2 = new Car("BMW",140,2, "1B");
        System.out.println("--- Verific daca doua masini sunt egale: ");
        System.out.println(c1.equals(c2));

    }
}
