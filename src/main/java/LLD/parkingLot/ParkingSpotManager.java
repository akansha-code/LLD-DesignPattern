package LLD.parkingLot;

import java.util.List;

public class ParkingSpotManager {
    ParkingSpot findSpot(List<ParkingFloor> floors, Vehicle vehicle)
    {
        for(ParkingFloor floor: floors)
        {
            for(ParkingSpot spot:floor.getSpots())
            {
                if(spot.canPark(vehicle))
                {
                    return spot;
                }
            }
        }
        return null;
    }
}
