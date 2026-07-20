package jit.com.system_design.system_design_learn.ElevatorDesign.services.impl;

import jit.com.system_design.system_design_learn.ElevatorDesign.Models.Elevator;
import jit.com.system_design.system_design_learn.ElevatorDesign.Models.Request;
import jit.com.system_design.system_design_learn.ElevatorDesign.services.IElevatorScheduler;

import java.util.List;

public class NearestElevatorScheduler implements IElevatorScheduler {
    @Override
    public Elevator assignElevator(Request request, List<Elevator> elevators) {
        int min = Integer.MAX_VALUE;
        Elevator assignedElevator = null;

        for (Elevator elevator : elevators){
            int distance = Math.abs(elevator.getCurrentFloor()-request.getOutsideRequest().getSourceFloor());
            if(distance < min){
                min = distance;
                assignedElevator = elevator;
            }
        }
        System.out.println("Assigning Elevator: "+assignedElevator.getId()+
                " for request: "+request.getOutsideRequest().getSourceFloor()+ " to "+
                request.getInsideRequest().getDestinationFloor());
        return assignedElevator;
    }
}
