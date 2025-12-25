package org.example.entity;

public class Display
{

    private Direction direction;
    private int floorNumber;
    
    public Display(Direction direction, int floorNumber)
    {
        this.direction = direction;
        this.floorNumber = floorNumber;
    }
    
    public Direction getDirection()
    {
        return direction;
    }

    public void setDirection(Direction direction)
    {

        this.direction = direction;
    }

    public int getFloorNumber()
    {

        return floorNumber;
    }

    public void setFloorNumber(int floorNumber)
    {

        this.floorNumber = floorNumber;
    }

}
