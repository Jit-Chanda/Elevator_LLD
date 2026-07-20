package jit.com.system_design.system_design_learn.ElevatorDesign.Models;

import jit.com.system_design.system_design_learn.ElevatorDesign.enums.Direction;

public class OutsideRequest {
    private int sourceFloor;
    private Direction direction;

    public OutsideRequest(){

    }

    public OutsideRequest(int sourceFloor, Direction direction) {
        this.sourceFloor = sourceFloor;
        this.direction = direction;
    }

    public int getSourceFloor() {
        return sourceFloor;
    }

    public void setSourceFloor(int sourceFloor) {
        this.sourceFloor = sourceFloor;
    }

    public Direction getDirection() {
        return direction;
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }
}
