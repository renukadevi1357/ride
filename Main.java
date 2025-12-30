public class Main{
    public static void main(String args[]){
        Passenger passenger=new Passenger("Airport","Auto");
        Passenger passenger1=new Passenger();
        cabRide cr=new cabRide();

        passenger1.setRideType("Cab");
        passenger1.setDesignation("Mall");

        if(passenger.getRideType()=="Auto"){
           cr.startRide(passenger.getDesignation());
        }
        if(passenger1.getRideType()=="Cab"){
            cr.startRide(passenger.getDesignation());
        }




    }
}
