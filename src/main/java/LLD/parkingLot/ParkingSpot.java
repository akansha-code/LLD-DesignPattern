package LLD.parkingLot;

public class ParkingSpot {
    private final int id;
    private final VehicleType vehicleType;
    private Vehicle vehicle;

    public ParkingSpot(int id, VehicleType vehicleType)
    {
        this.id = id;
        this.vehicleType = vehicleType;
    }

    public boolean isAvailable()
    {
        return vehicle==null;
    }

    public boolean canPark(Vehicle vehicle)
    {
        return isAvailable() && vehicleType == vehicle.getType();
    }

    public boolean park(Vehicle vehicle)
    {
        if(!canPark(vehicle))
            return false;
        this.vehicle = vehicle;
        return true;
    }

    public void unpark(Vehicle vehicle)
    {
        this.vehicle = null;
    }
}
