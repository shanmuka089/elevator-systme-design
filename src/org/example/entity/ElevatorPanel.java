package org.example.entity;

import java.util.Map;

public class ElevatorPanel
{
    private Display display;
    
    private Map<Integer, Button> buttons;
    
    private Button closeButton;
    
    private Button openButton;
    
    public ElevatorPanel()
    {

    }
    
    public ElevatorPanel(Display display, Map<Integer, Button> buttons, Button closeButton, Button openButton)
    {
        this.display = display;
        this.buttons = buttons;
        this.closeButton = closeButton;
        this.openButton = openButton;
    }

    public Display getDisplay()
    {

        return display;
    }

    public void setDisplay(Display display)
    {

        this.display = display;
    }

    public Map<Integer, Button> getButtons()
    {

        return buttons;
    }

    public void setButtons(Map<Integer, Button> buttons)
    {

        this.buttons = buttons;
    }

    public Button getCloseButton()
    {

        return closeButton;
    }

    public void setCloseButton(Button closeButton)
    {

        this.closeButton = closeButton;
    }

    public Button getOpenButton()
    {

        return openButton;
    }

    public void setOpenButton(Button openButton)
    {

        this.openButton = openButton;
    }

}
