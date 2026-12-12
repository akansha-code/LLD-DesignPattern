package LLD.parkingLot;

import java.util.ArrayList;
import java.util.List;

public class ParkingFloor {
    private final int floorNumber;
    private  List<ParkingSpot> spots;

    public ParkingFloor(int floorNumber)
    {
        this.floorNumber = floorNumber;
    }

    public ParkingFloor(int floorNumber, List<ParkingSpot> list) {
        this.floorNumber = floorNumber;
        this.spots = list;
    }

    public void addSpot(ParkingSpot spot)
    {
        spots.add(spot);
    }

    public List<ParkingSpot> getSpots()
    {
        List<ParkingSpot> result = new ArrayList<>();
        for(ParkingSpot spot: spots)
        {
            if(spot.isAvailable())
            {
                result.add(spot);
            }
        }
        return result;
    }

    public int getFloorNumber()
    {
        return floorNumber;
    }
}
