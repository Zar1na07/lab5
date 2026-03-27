public class Flight {
    private String flightID;
    private String destination;
    private BoardingPass boardingPass;
    Flight(String flightID, String destination, String seatNumber, String gate){
        this.flightID=flightID;
        this.destination=destination;
        this.boardingPass=new BoardingPass(seatNumber,gate);
    }

    public void displayFlight(){
        System.out.println("Flight ID: "+flightID+", Destination: "+destination);
        System.out.println(boardingPass);
    }
}
