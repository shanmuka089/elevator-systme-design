package org.example.entity;

public class Request
{
    
    private int destinationFloor;
    
    private int sourceFloor;
    
    private Direction direction;
    
    public Request(int destinationFloor, int sourceFloor, Direction direction)
    {
        this.destinationFloor = destinationFloor;
        this.sourceFloor = sourceFloor;
        this.direction = direction;
    }
    
    public Request()
    {
    
    }

    public int getDestinationFloor()
    {

        return destinationFloor;
    }

    public void setDestinationFloor(int destinationFloor)
    {

        this.destinationFloor = destinationFloor;
    }

    public int getSourceFloor()
    {

        return sourceFloor;
    }

    public void setSourceFloor(int sourceFloor)
    {

        this.sourceFloor = sourceFloor;
    }

    public Direction getDirection()
    {

        return direction;
    }

    public void setDirection(Direction direction)
    {

        this.direction = direction;
    }

}
