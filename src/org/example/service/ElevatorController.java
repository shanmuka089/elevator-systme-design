package org.example.service;

import org.example.entity.Elevator;
import org.example.entity.Request;

import java.util.List;
import java.util.PriorityQueue;

public class ElevatorController
{
    
    private PriorityQueue<Request> upQueue; // minHeap
    private PriorityQueue<Request> downQueue; // maxHeap

    private List<Elevator> elevators;
    
    private ElevatorSelectionStrategy elevatorSelectionStrategy;
    
    public ElevatorController(PriorityQueue<Request> upQueue, PriorityQueue<Request> downQueue, List<Elevator> elevators, ElevatorSelectionStrategy elevatorSelectionStrategy)
    {
        this.upQueue = upQueue;
        this.downQueue = downQueue;
        this.elevators = elevators;
        this.elevatorSelectionStrategy = elevatorSelectionStrategy;
    }
    
    public ElevatorController()
    {
    
    }
    
//    8th floor -> requestElevator(8, down) -> elevatorSelectionStrategy -> elevator(down) -> 8th floor door open -> 7th floor
//        check  if maxHeap.peek() == 7 door open maxHeap.poll() else move to 6th floor
//        check if maxHeap.peek() == 6 door open else move maxHeap.poll() to 5th floor
//        check if maxHeap.peek() == 5 door open else move maxHeap.poll() to 4th floor
//        
    
    
    
    
    

}
