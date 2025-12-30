public class cabRide {
    private int rideId;
    private int fare ;


    public cabRide(int rideId,int fare){
         this.rideId=rideId;
         this.fare=fare;
    }
    public  cabRide(){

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
     this.fare=200 ;
     System.out.println("Ride started to Airport");
     System.out.println(this.fare);
    }
}
