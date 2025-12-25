package org.example.entity;

public class FloorPanel
{
    private Button callUpButton;
    private Button callDownButton;
    private Display display;
    
    public FloorPanel()
    {
        
    }
    
    public FloorPanel(Button callUpButton, Button callDownButton, Display display)
    {
        this.callUpButton = callUpButton;
        this.callDownButton = callDownButton;
        this.display = display;
    }
    
    public Button getCallUpButton()
    {
        return callUpButton;
    }
    
    public void setCallUpButton(Button callUpButton)
    {
        this.callUpButton = callUpButton;
    }
    
    public Button getCallDownButton()
    {
        return callDownButton;
    }
    
    public void setCallDownButton(Button callDownButton)
    {
        this.callDownButton = callDownButton;
    }
    
    public Display getDisplay()
    {
        return display;
    }
    
    public void setDisplay(Display display)
    {
        this.display = display;
    }

}
