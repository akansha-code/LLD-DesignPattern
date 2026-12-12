package LLD.elevator;

import java.util.Set;
import java.util.TreeSet;

public class ElevatorScheduler {
    Integer getNextStop(int currentfloor, Directions directions, Set<Integer> stops)
    {
        if(stops.isEmpty())
            return null;
        TreeSet<Integer> sorted = new TreeSet<>(stops);

        if(directions == Directions.UP)
        {
            Integer next = sorted.higher(currentfloor);
            if(next!=null)
                return next;
            return sorted.lower(currentfloor);
        }

        if(directions == Directions.DOWN)
        {
            Integer next = sorted.lower(currentfloor);
            if(next !=null)
                return next;
            return sorted.higher(currentfloor);
        }

        // IDLE
        Integer nearest = null;
        int minDistance = Integer.MAX_VALUE;
        for(int floor :  stops)
        {
            int distance = Math.abs(floor-currentfloor);
            if(distance < minDistance)
            {
                minDistance = distance;
                nearest = floor;
            }
        }
        return nearest;
    }
}
