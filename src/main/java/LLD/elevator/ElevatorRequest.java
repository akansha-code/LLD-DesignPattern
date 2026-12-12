package LLD.elevator;

public class ElevatorRequest  {
    final int sourceFloor;
    final int destinationFloor;
    final Directions directions;
    boolean pickedUp  = false;

    ElevatorRequest(int sourceFloor, int destinationFloor) throws IllegalArgumentException {
        if(sourceFloor==destinationFloor)
        {
            throw new IllegalArgumentException("source and destionation can't be same");
        }
        this.sourceFloor = sourceFloor;
        this.destinationFloor = destinationFloor;
        this.directions = destinationFloor>sourceFloor?Directions.UP:Directions.DOWN;
    }
}
