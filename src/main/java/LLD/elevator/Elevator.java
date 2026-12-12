package LLD.elevator;

import LLD.ratelimiter.RateLimiter;

import java.util.*;

public class Elevator implements Runnable {
    final int id;

    private int currentFloor = 0;
    private Directions directions = Directions.IDLE;
    private List<ElevatorRequest> requestList = new ArrayList<>();
    private ElevatorScheduler schedulers = new ElevatorScheduler();
    private boolean running = true;

    Elevator(int id)
    {
        this.id = id;
    }

    synchronized boolean addRequest(ElevatorRequest request)
    {
        if(!running)
            return  false;
        requestList.add(request);
        notifyAll();
        return true;
    }

    synchronized int getCurrentFloor()
    {
        return currentFloor;
    }

    synchronized Directions getDirections()
    {
        return directions;
    }

    synchronized int getPendingRequest()
    {
        return requestList.size();
    }

    synchronized  int getScore(ElevatorRequest request)
    {
        int distance = Math.abs(currentFloor-request.sourceFloor);
        if(directions == Directions.IDLE)
            return distance;
        if(directions == request.directions)
            return distance;
        return distance+100;
    }


    // get pending pickup and desitnation floors
    Set<Integer> getStops()
    {
        Set<Integer> stops = new HashSet<>();
        for(ElevatorRequest r: requestList)
        {
            stops.add(r.pickedUp? r.destinationFloor:r.sourceFloor);
        }
        return stops;

    }

    void serveFloor()
    {
        Iterator<ElevatorRequest> it = requestList.iterator();
        while(it.hasNext())
        {
            ElevatorRequest r = it.next();

            if(!r.pickedUp && r.sourceFloor==currentFloor
                && (directions == Directions.IDLE || directions == r.directions))
            {
                r.pickedUp = true;
                if(directions == Directions.IDLE)
                    directions = r.directions;
                System.out.println("Picked up at" + currentFloor);
            }

            if(r.pickedUp && r.destinationFloor==currentFloor)
            {
                System.out.println("dropped at"+currentFloor);
                it.remove();
            }

        }
    }

    void moveOneFloor(int target)
    {
        if(target == currentFloor)
            return;
        directions = target>currentFloor?Directions.UP:Directions.DOWN;
        currentFloor+=target>currentFloor?1:-1;
        System.out.println("Elevator is "+id+" at floor"+ currentFloor);
    }

    @Override
    public void run() {
        try
        {
            while(true)
            {
                synchronized (this)
                {
                    while (requestList.isEmpty() && running)
                    {
                        directions = Directions.IDLE;
                        wait();
                    }
                    if(requestList.isEmpty() && !running)
                    {
                        break;
                    }
                    serveFloor();
                    Set<Integer> stops = getStops();
                    if(!stops.isEmpty())
                    {
                        int next = schedulers.getNextStop(currentFloor,directions,stops);
                        if(next == currentFloor)
                        {
                            directions = Directions.IDLE;
                            serveFloor();
                        }
                        else
                        {
                            moveOneFloor(next);
                        }
                    }
                }
                Thread.sleep(300);
            }
        }
        catch (InterruptedException e)
        {
            Thread.currentThread().interrupt();
        }
    }

    synchronized void shuddown()
    {
        running = false;
        notifyAll();
    }
}
