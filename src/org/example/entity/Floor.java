package org.example.entity;

public class Floor
{
    private int floorNumber;
    private FloorPanel floorPanel;
    
    public Floor()
    {

    }
    
    public Floor(int floorNumber, FloorPanel floorPanel)
    {
        this.floorNumber = floorNumber;
        this.floorPanel = floorPanel;
    }


    public int getFloorNumber()
    {

        return floorNumber;
    }

    public void setFloorNumber(int floorNumber)
    {

        this.floorNumber = floorNumber;
    }

    public FloorPanel getFloorPanel()
    {

        return floorPanel;
    }

    public void setFloorPanel(FloorPanel floorPanel)
    {

        this.floorPanel = floorPanel;
    }

}
