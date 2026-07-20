package jit.com.system_design.system_design_learn.ElevatorDesign.Models;

public class Request {
    private OutsideRequest outsideRequest;
    private InsideRequest insideRequest;

    public Request(OutsideRequest outsideRequest, InsideRequest insideRequest) {
        this.outsideRequest = outsideRequest;
        this.insideRequest = insideRequest;
    }

    public OutsideRequest getOutsideRequest() {
        return outsideRequest;
    }

    public void setOutsideRequest(OutsideRequest outsideRequest) {
        this.outsideRequest = outsideRequest;
    }

    public InsideRequest getInsideRequest() {
        return insideRequest;
    }

    public void setInsideRequest(InsideRequest insideRequest) {
        this.insideRequest = insideRequest;
    }
}
