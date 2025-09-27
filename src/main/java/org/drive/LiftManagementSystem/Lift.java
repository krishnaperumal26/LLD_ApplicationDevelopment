package org.drive.LiftManagementSystem;

public class Lift {
    private String name;
    private int currentFloor;
    private int minFloor;
    private int maxFloor;
    private int capacity;
    private boolean isUnderMaintenance;
    private Direction currentDirection;
    private int lastOperationalFloor;

    public enum Direction
    {
        UP, DOWN, IDLE
    }

    public Lift(String name, int minFloor, int maxFloor, int capacity)
    {
        this.name = name;
        this.minFloor = minFloor;
        this.maxFloor = maxFloor;
        this.capacity = capacity;
        this.isUnderMaintenance = false;
        this.currentFloor = 0;
        this.currentDirection = Direction.IDLE;
    }
    public String getName() {
        return name;
    }
    public int getCurrentFloor() {
        return currentFloor;
    }
    public void setCurrentFloor(int currentFloor) {
        this.currentFloor = currentFloor;
        if(!isUnderMaintenance)
        {
            this.lastOperationalFloor = currentFloor;
        }
    }
    public int getMinFloor() {
        return minFloor;
    }
    public int getMaxFloor() {
        return maxFloor;
    }
    public int getCapacity() {
        return capacity;
    }
    public boolean isUnderMaintenance() {
        return isUnderMaintenance;
    }
    public void setUnderMaintenance(boolean underMaintenance) {
        isUnderMaintenance = underMaintenance;
        if(underMaintenance)
        {
            this.lastOperationalFloor = currentFloor;
            this.currentFloor = -1;
        }
        else {
            this.currentFloor = this.lastOperationalFloor;
        }
    }
    public void setCurrentDirection(Direction direction) {
        this.currentDirection = direction;
    }
    public Direction getCurrentDirection() {
        return currentDirection;
    }
    public int calculateStop(int sourceFloor, int destinationFloor)
    {
        if(sourceFloor>destinationFloor)
        {
            return sourceFloor-destinationFloor;
        }
        return destinationFloor-sourceFloor;
    }
    @Override
    public String toString()
    {
        if(isUnderMaintenance)
        {
            return name+"M";
        }
        else
        {
            return name;
        }
    }


}
