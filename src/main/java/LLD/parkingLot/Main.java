package LLD.parkingLot;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        ParkingFloor floor1 = new ParkingFloor(1,
        Arrays.asList(new ParkingSpot(1,VehicleType.BIKE),new ParkingSpot(2,VehicleType.CAR)));

        ParkingLot lot = new ParkingLot(Arrays.asList(floor1));

        Vehicle car = new Vehicle("KA01A1234",VehicleType.CAR);

        Ticket ticket = lot.parkVehicle(car);

        if(ticket!=null) {
            System.out.println("Parked" + ticket);
        }
    }
}
