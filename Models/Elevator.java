package jit.com.system_design.system_design_learn.ElevatorDesign.Models;

import jit.com.system_design.system_design_learn.ElevatorDesign.enums.Direction;
import jit.com.system_design.system_design_learn.ElevatorDesign.enums.ElevatorState;

import java.util.LinkedList;
import java.util.Queue;

public class Elevator implements Runnable{
    private int id;
    private int currentFloor;
    private Direction direction;
    private ElevatorState elevatorState;
    private Queue<Request> requestQueue;

    public Elevator(int id, int currentFloor) {
        this.id = id;
        this.currentFloor = currentFloor;
        this.direction = Direction.IDLE;
        this.elevatorState = ElevatorState.IDLE;
        this.requestQueue = new LinkedList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCurrentFloor() {
        return currentFloor;
    }

    public void setCurrentFloor(int currentFloor) {
        this.currentFloor = currentFloor;
    }

    public Direction getDirection() {
        return direction;
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    public ElevatorState getElevatorState() {
        return elevatorState;
    }

    public void setElevatorState(ElevatorState elevatorState) {
        this.elevatorState = elevatorState;
    }

    public Queue<Request> getRequestQueue() {
        return requestQueue;
    }

    public void setRequestQueue(Queue<Request> requestQueue) {
        this.requestQueue = requestQueue;
    }

    public void submitRequest(Request request){
        System.out.println("Adding Request to Elevator: "+id);
        requestQueue.offer(request);
    }

    public void processRequest(Request request) throws InterruptedException {
        //move to source floor
        moveTo(request.getOutsideRequest().getSourceFloor());

        //stop and open door, then close the door
        operateDoor();

        //move to destination floor
        moveTo(request.getInsideRequest().getDestinationFloor());

        //stop and open door, then close the door
        operateDoor();

        direction = Direction.IDLE;
        elevatorState = ElevatorState.IDLE;
    }

    private void moveTo(int targetedFloor) throws InterruptedException {
        while(currentFloor != targetedFloor){
            if(currentFloor < targetedFloor){
                //move up to reach target floor
                direction = Direction.UP;
                elevatorState = ElevatorState.MOVING_UP;
                currentFloor++;
            }else{
                //move down to reach target floor
                direction = Direction.DOWN;
                elevatorState = ElevatorState.MOVING_DOWN;
                currentFloor--;
            }

            System.out.println("Elevator " + id + " has reached floor [" + currentFloor + "]");
            Thread.sleep(1000);
        }
    }

    private void operateDoor() throws InterruptedException {
        ElevatorState prevState = elevatorState;
        elevatorState = ElevatorState.STOPPED;
        System.out.println("OPENING DOOR of Elevator " + id);
        Thread.sleep(1000);
        System.out.println("CLOSING DOOR of Elevator " + id);
        elevatorState = prevState;
    }

    @Override
    public void run() {
        System.out.println("Thread running: "+Thread.currentThread().getName());
        while (true) {
            try {
                if (!requestQueue.isEmpty()) {
                    Request request = requestQueue.poll();
                    processRequest(request);
                }
            } catch (InterruptedException e) {
                System.err.println("Exception is operating elevator " + e.getMessage());
            }
        }
    }
}
