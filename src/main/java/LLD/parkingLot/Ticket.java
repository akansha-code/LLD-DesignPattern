package LLD.parkingLot;

import java.util.UUID;

public class Ticket {
    String id;
    Vehicle vehicle;
    ParkingSpot spot;

    Ticket( Vehicle vehicle, ParkingSpot parkingSpot)
    {
        this.id = UUID.randomUUID().toString();
        this.vehicle = vehicle;
        this.spot = parkingSpot;
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "id='" + id + '\'' +
                ", vehicle=" + vehicle +
                ", spot=" + spot +
                '}';
    }
}
