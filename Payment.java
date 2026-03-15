public class Payment extends MilizCruiseAgency{
    public double amount;
    public String method;

    public Payment(String agencyName, String location, double amount, String method){
        super(agencyName, location);
        this.agencyName = agencyName;
        this.location = location;
        this.amount = amount;
        this.method = method;
    }
    
    public void pay(){
        System.out.println("Paying $" + amount + "with" + method + "...");
        System.out.println("Payment Successful");
    }
    
    
}
