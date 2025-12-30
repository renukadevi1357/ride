public class AutoRide {
    private int rideId;
    private int fare;


    public AutoRide(int rideId,int fare){
        this.rideId=rideId;
        this.fare=fare;
    }
    public  AutoRide(){

    }

    public int getRideId() {
        return rideId;
    }
    public void setRideID(int rideId) {
        this.rideId = rideId;
    }

    public int getFare() {
        return fare;
    }

    public void setFare(int fare) {
        this.fare = fare;
    }



    public void startRide(String designation){
        fare=100;
        System.out.println("Ride started to Mall");
        System.out.println(fare);
    }
}
