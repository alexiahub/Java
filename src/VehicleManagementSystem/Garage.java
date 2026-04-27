package VehicleManagementSystem;

public class Garage {
    private Vehicle[] fleet;
    private int size;

    public Garage(int capacity)
    {
        fleet = new Vehicle[capacity];
        size=0;
    }

    public Vehicle[] getFleet() { return fleet;}
    public void setFleet(Vehicle[] fleet) { this.fleet = fleet;}

    public int getSize() { return size;}
    public void setSize(int size) { this.size = size;}

    public void add(Vehicle v)
    {
        if(size == fleet.length)
            throw new RuntimeException("Full!");
        if(findById(v.getId())!=null)
            throw new RuntimeException("Duplicate id!");

        fleet[size++]=v;
    }

    public Vehicle findById(String id)
    {
        for(int i=0;i<size;i++)
            if(fleet[i].getId().equals(id))
                return fleet[i];
        return null;
    }

    public void rentById(String id)
    {
        findById(id).rent();
    }

    public void returnById(String id, int drivenKm)
    {
        findById(id).returnVehicle(drivenKm);
    }

    public void printAvailable()
    {
        System.out.println("Vehicles available: ");
        for(int i=0;i<size;i++)
            if(fleet[i].isRented())
                System.out.println(fleet[i]);
    }

    public void printNeedsService()
    {
        System.out.println("Vehicles that need service: ");
        for(int i=0;i<size;i++)
            if(fleet[i].needsService())
                System.out.println(fleet[i]);
    }

    public void printRentalEstimate(String id, int days)
    {
        Vehicle v = findById(id);
        System.out.println(v.rentalPrice(days));
    }
}
