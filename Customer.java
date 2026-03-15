public class Customer extends MilizCruiseAgency {
    public String name;
    public String email;
    public double budget;
    public int number;

    public Customer (String agencyName, String location, String name, String email, double budget, int number){
        super(agencyName, location);
        this.agencyName = agencyName;
        this.location = location;
        this.name = name;
        this.email = email;
        this.budget = budget;
        this.number = number;
    }

    public void showCustomer(){
        System.out.println("Customer: "+ name);
        System.out.println("Email: " + email);
        System.out.println("Budget: $ " + budget);
        System.out.println("Phone number: " + number);
    }


}

