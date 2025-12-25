ELEVATOR SYSTEM DESIGN

Functional requirements:

-> Elevator can be operated from any floor
-> It should be in one of these three states
- moving up
- moving down
- static position
-> should display floor number inside elevator
-> should able to select floor number inside the elevator
-> It should open the door whenever the selected floor arrives
-> It should close the door when no one is at entrance of the elevator


Non Functional requirements:

Scalable to multiple elevators to reduce the wait time
Should Handle concurrency - should be able to manage when it is requested from different floors
Low latency - while taking decisions for which floor to go


Entities(Components)

-> Elevator
-> Floor
-> Floor Pannel
-> Display
-> Elevator pannel
-> Direction(ENUM)
-> Elevator controller
-> Button


Relationships:
(has a)
aggregation
Elevator controller ------> Elevator

Elevator controller -----> Floor

      (has a)
     compositon 
Floor -----> Floor Pannel

             has a 
           (composition)
FloorPannel ------> Display

            has a 
         (composition)
Elevator ------> Elevator pannel

               has a 
           (composition)
Elevatorpannel ------> Display

                has a
              (composition)
ElevatorPannel ------>  Button


properties:


Floor
-------
- number
- floor pannel

FloorPannel
------------
- Display
- UpButton
- DownButton

Elevator
---------
- ElevatorId
- ElevatorPannel
- boolean: isOpen
- capacity
- CurrentPositon
- Direction

ElevatorPannel
---------------
- display
- Map<Integer,Button>
- Button : <>
- Button : ><
- ElevatorId

Button
--------
label


Request
--------
- destinationPosition


display
-------
Direction
floor number

ElevatorController
-------------------
- queue<Request>
- List<Elevator>
- MoveStrategy()
- openDoors()
- closeDoors()
- requestElevator()