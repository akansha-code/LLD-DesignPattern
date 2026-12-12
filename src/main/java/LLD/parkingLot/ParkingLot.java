package LLD.parkingLot;

import java.util.*;

public class ParkingLot {
    List<ParkingFloor> floors;
    ParkingSpotManager parkingSpotManager = new ParkingSpotManager();
    Map<String, Ticket> ticketMap = new HashMap<>();
    Set<String> parkedVehicle = new HashSet<>();

    ParkingLot(List<ParkingFloor> floors)
    {
        this.floors = new ArrayList<>(floors);
    }

    synchronized Ticket parkVehicle(Vehicle vehicle)
    {
        if(parkedVehicle.contains(vehicle.getNumber()))
        {
            System.out.println("Already parked");
            return null;
        }

        ParkingSpot spot = parkingSpotManager.findSpot(floors,vehicle);

        if(spot ==null)
        {
            System.out.println("Parking full");
            return null;
        }

        spot.park(vehicle);

        Ticket ticket = new Ticket(vehicle, spot);
        ticketMap.put(ticket.id,ticket);
        parkedVehicle.add(vehicle.getNumber());
        return ticket;
    }

    //unpark

    synchronized boolean unpark(String ticketId)
    {
        Ticket ticket = ticketMap.remove(ticketId);
        if(ticket ==null)
        {
            System.out.println("Invalid ticket");
            return false;
        }

        ticket.spot.unpark(ticket.vehicle);
        parkedVehicle.remove(ticket.vehicle.getNumber());
        return true;
    }
}
