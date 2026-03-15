public class TravelPackage extends MilizCruiseAgency {
    public String name;
    public double price;

    public TravelPackage(String agencyName, String location, String name, double price ){
        super(agencyName, location);
        this.agencyName = agencyName;
        this.location = location;
        this.name = name;
        this.price = price;
    }

    public void showPackage(){
        System.out.println("Package: " + name + price);
    }
}
