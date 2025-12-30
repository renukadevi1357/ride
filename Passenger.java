public class Passenger {
    private String designation;
    private String rideType;
    private int rideId;
    private int fare;

    public Passenger(String designation,String rideType){
        this.designation=designation;
        this.rideType=rideType;
    }
    public Passenger(){

    }


    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getRideType() {
        return rideType;
    }

    public void setRideType(String rideType) {
        this.rideType = rideType;
    }

    public int getRideId() {
        return rideId;
    }

    public void setRideId(int rideId) {
        this.rideId = rideId;
    }

    public int getFare() {
        return fare;
    }

    public void setFare(int fare) {
        this.fare = fare;
    }
}
