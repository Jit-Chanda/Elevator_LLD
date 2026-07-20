package jit.com.system_design.system_design_learn.ElevatorDesign.services;

import jit.com.system_design.system_design_learn.ElevatorDesign.Models.Elevator;
import jit.com.system_design.system_design_learn.ElevatorDesign.Models.Request;

import java.util.List;

public interface IElevatorScheduler {
    Elevator assignElevator(Request request, List<Elevator> elevators);
}
