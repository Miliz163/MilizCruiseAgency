public class MilizCruiseAgency{
    public String agencyName;
    public String location;

    public MilizCruiseAgency(String agencyName, String location){
        this.agencyName = agencyName;
        this.location = location;
    }

    public MilizCruiseAgency(Customer customer, Cruise cruise, Cabin cabin, TravelPackage travelPackage) {
      
    }

    public void showInfo(){
        System.out.println("Welcome to" + agencyName + location + "!");
        System.out.println("We help you book and plan your cruise trip!\n");
    }


    
}