package jit.com.system_design.system_design_learn.ElevatorDesign.Models;

public class InsideRequest {
    private int destinationFloor;

    public InsideRequest(int destinationFloor) {
        this.destinationFloor = destinationFloor;
    }

    public int getDestinationFloor() {
        return destinationFloor;
    }

    public void setDestinationFloor(int destinationFloor) {
        this.destinationFloor = destinationFloor;
    }
}
