package jit.com.system_design.system_design_learn.ElevatorDesign.services;

import jit.com.system_design.system_design_learn.ElevatorDesign.Models.Elevator;
import jit.com.system_design.system_design_learn.ElevatorDesign.Models.InsideRequest;
import jit.com.system_design.system_design_learn.ElevatorDesign.Models.OutsideRequest;
import jit.com.system_design.system_design_learn.ElevatorDesign.Models.Request;
import jit.com.system_design.system_design_learn.ElevatorDesign.enums.Direction;

import java.util.ArrayList;
import java.util.List;

public class ElevatorSystem {
    private List<Elevator> elevators;
    private IElevatorScheduler elevatorScheduler;

    public ElevatorSystem(int count, IElevatorScheduler elevatorScheduler) {
        this.elevators = new ArrayList<>();
        this.elevatorScheduler = elevatorScheduler;

        for(int i=0; i<count; i++){
            Elevator elevator = new Elevator(i,0);
            System.out.println("Elevator number: "+i+" created");
            elevators.add(elevator);

            new Thread(elevator).start();
        }
    }

    public void request(int sourceFloor, int destinationFloor){
        System.out.println("Adding New Request");
        OutsideRequest outsideRequest = new OutsideRequest();
        outsideRequest.setSourceFloor(sourceFloor);
        Request newRequest = null;
        if(sourceFloor < destinationFloor){
            outsideRequest.setDirection(Direction.UP);
            newRequest = new Request(outsideRequest, new InsideRequest(destinationFloor));
        }else{
            outsideRequest.setDirection(Direction.DOWN);
            newRequest = new Request(outsideRequest, new InsideRequest(destinationFloor));
        }


        Elevator elevator = elevatorScheduler.assignElevator(newRequest, elevators);
        elevator.submitRequest(newRequest);
    }


}
