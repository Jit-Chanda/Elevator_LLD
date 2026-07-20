package jit.com.system_design.system_design_learn.ElevatorDesign;

import jit.com.system_design.system_design_learn.ElevatorDesign.services.ElevatorSystem;
import jit.com.system_design.system_design_learn.ElevatorDesign.services.impl.NearestElevatorScheduler;

public class Driver {
    public static void main(String[] args) throws InterruptedException {
        ElevatorSystem elevatorSystem = new ElevatorSystem(2, new NearestElevatorScheduler());

        elevatorSystem.request(2,4);
        Thread.sleep(3000);
        elevatorSystem.request(1,5);
    }
}
