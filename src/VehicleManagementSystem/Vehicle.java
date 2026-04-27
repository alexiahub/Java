package VehicleManagementSystem;

abstract class Vehicle {
    private String brand;
    private double speed;
    private String id;
    private int mileage;
    private boolean rented;

    public Vehicle()
    {
        this.brand="";
        this.speed=0;
    }

    public Vehicle(String brand, double speed, String id)
    {
        this.brand=brand;
        this.speed=speed;
        this.id=id;
        this.mileage=0;
        this.rented=false;
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "brand='" + brand + '\'' +
                ", speed=" + speed +
                ", id='" + id + '\'' +
                ", mileage=" + mileage +
                ", rented=" + rented +
                '}';
    }

    public String getBrand() { return brand;}
    public void setBrand(String brand) { this.brand = brand;}

    public double getSpeed() { return speed;}
    public void setSpeed(double speed) { this.speed = speed;}

    public String getId() { return id;}
    public void setId(String id) { this.id = id;}

    public int getMileage() { return mileage;}
    public void setMileage(int mileage) { this.mileage = mileage;}

    public boolean isRented() { return rented;}
    public void rent()
    {
        if(rented)
            throw new RuntimeException("Already rented!");
        rented=true;
    }

    public void returnVehicle(int drivenKm)
    {
        if(!rented)
            throw new RuntimeException("Vehicle not rented!");
        if(drivenKm <=0) throw new RuntimeException("Invalid km!");
        mileage+=drivenKm;
        rented=false;
    }

    public abstract void move();
    public abstract boolean needsService();
    public abstract double rentalPrice(int days);
}

class Car extends Vehicle {
    private int doors;

    public Car(String brand,double speed, int doors, String id)
    {
        super(brand,speed,id);
        this.doors = doors;
    }

    public int getDoors() { return doors;}
    public void setDoors(int doors) { this.doors = doors;}

    @Override
    public void move() {
        System.out.println("Car is driving");
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Car))
            return false;
        Car c = (Car) obj;
        return this.getId().equals(c.getId());
    }

    @Override
    public boolean needsService() {
       return getMileage() >=10000;
    }

    @Override
    public double rentalPrice(int days) {
        if(doors<4)
            return 50*days;
        else
            return 50*days*1.1;
    }
}

class Motorcycle extends Vehicle {
    private boolean hasSideCar;

    public Motorcycle(String brand,double speed,String id, boolean hasSideCar)
    {
        super(brand,speed,id);
        this.hasSideCar=hasSideCar;
    }

    @Override
    public void move()
    {
        System.out.println("Motorcycle is riding");
    }

    @Override
    public boolean needsService() {
        return getMileage() >=6000;
    }

    @Override
    public double rentalPrice(int days) {
        double price = 30*days;
        if(hasSideCar)
            price+=15*days;
        return price;
    }
}

class Truck extends Vehicle {
    private double loadCapacity;

    public Truck(String brand,double speed,String id, double loadCapacity)
    {
        super(brand,speed,id);
        this.loadCapacity=loadCapacity;
    }

    @Override
    public void move()
    {
        System.out.println("Truck is hauling");
    }

    @Override
    public boolean needsService() {
        return getMileage() >=15000;
    }

    @Override
    public double rentalPrice(int days) {
        return (80+0.02*loadCapacity)*days;
    }
}
