package org.example.entity;

public class Elevator
{
    
    private int elevatorId;
    
    private ElevatorPanel elevatorPanel;
    
    private boolean isOpen;
    
    private int capacity;
    
    private int currentFloor;
    
    private Direction direction;
    
    
    public Elevator(int elevatorId, ElevatorPanel elevatorPanel, boolean isOpen, int capacity, int currentFloor, Direction direction)
    {
        this.elevatorId = elevatorId;
        this.elevatorPanel = elevatorPanel;
        this.isOpen = isOpen;
        this.capacity = capacity;
        this.currentFloor = currentFloor;
        this.direction = direction;
    }

    public Elevator()
    {

    }

    public int getElevatorId()
    {

        return elevatorId;
    }

    public void setElevatorId(int elevatorId)
    {

        this.elevatorId = elevatorId;
    }

    public ElevatorPanel getElevatorPanel()
    {

        return elevatorPanel;
    }

    public void setElevatorPanel(ElevatorPanel elevatorPanel)
    {

        this.elevatorPanel = elevatorPanel;
    }

    public boolean isOpen()
    {

        return isOpen;
    }

    public void setOpen(boolean open)
    {

        isOpen = open;
    }

    public int getCapacity()
    {

        return capacity;
    }

    public void setCapacity(int capacity)
    {

        this.capacity = capacity;
    }

    public int getCurrentFloor()
    {

        return currentFloor;
    }

    public void setCurrentFloor(int currentFloor)
    {

        this.currentFloor = currentFloor;
    }

    public Direction getDirection()
    {

        return direction;
    }

    public void setDirection(Direction direction)
    {

        this.direction = direction;
    }
    
    public void move()
    {
        System.out.println("Elevator is moving");   
    }
    
    public void openDoor()
    {
        System.out.println("Elevator door is opening");   
    }
    
    public void closeDoor()
    {
        System.out.println("Elevator door is closing");   
    }

}
