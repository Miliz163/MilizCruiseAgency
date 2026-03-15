public class Cabin extends MilizCruiseAgency{
    public String type;
    public double extraPrice;

    public  Cabin(String agencyName, String location,  String type, double extraPrice) {
        super(agencyName, location);
        this.agencyName = agencyName;
        this.location = location;
        this.type = type;
        this.extraPrice = extraPrice;
    }

    public void showCabin() {
        System.out.println("Cabin: " + type + "(Extrea $"+ extraPrice + ")");
    }
    
}
