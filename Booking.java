public class Booking extends MilizCruiseAgency{
    public Customer customer;
    public Cruise cruise;
    public Cabin cabin;
    public TravelPackage travelPackage;

    public Booking(Customer customer, Cruise cruise, Cabin cabin, TravelPackage travelPackage){
        super(customer, cruise, cabin, travelPackage);
        this.customer = customer;
        this.cruise = cruise;
        this.cabin = cabin;
        this.travelPackage = travelPackage;

    }

    public double getTotal(){
        double total = cruise.price + cabin.extraPrice + travelPackage.price;
        return total;
    }

    public void showBooking(){
        System.out.println("\n BOOKING DETAILS ");
        System.out.println("Customer: "+ customer.name);
        System.out.println("Email: "+ customer.email);
        System.out.println("Phone number: "+ customer.number);

        System.out.println("Cruise Destination: "+ cruise.destination);
        System.out.println("Cruise Date: "+ cruise.date);
        System.out.println("Cruise Price: "+ cruise.price);

        System.out.println("Cabin Type: "+ cabin.type);
        System.out.println("Cabin Extra Price: "+ cabin.extraPrice);

        System.out.println("Package: "+ travelPackage.name);
        System.out.println("Package Price: "+ travelPackage.price);

        System.out.println("Total Price: "+ getTotal());



    }

}
