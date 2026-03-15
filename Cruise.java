public class Cruise{
    public String destination;
    public String date;
    public double price;

    public Cruise( String destination, String date, double price) {
        this.destination = destination;
        this.date = date;
        this.price = price;

    }

    public Cruise(String agencyName, String location, String string, String string2, int i) {
        
    }

    public void showCruise(){
        System.out.println(destination + " Cruise on" + date + " -$" + price);
    }
    

    
}
