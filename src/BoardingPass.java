public class BoardingPass {
    private String seatNumber;
    private String gate;
    BoardingPass(String seatNumber,String gate){
        this.seatNumber=seatNumber;
        this.gate=gate;
    }

    public String toString(){
        return "seatnumber: "+seatNumber+", gate: "+gate;

    }
}
