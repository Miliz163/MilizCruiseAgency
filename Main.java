import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String agencyName = "MILIZ Cruise Agency";
        String location = "Philippines";

        MilizCruiseAgency agency = new MilizCruiseAgency(agencyName, location);
        agency.showInfo();

        System.out.println();
        System.out.println("Please enter your information.");

        System.out.print("Full name: ");
        String name = input.nextLine();

        System.out.print("Phone number: ");
        int number = input.nextInt();
        input.nextLine();

        System.out.print("Email: ");
        String email = input.nextLine();

        System.out.print("Budget: ");
        double budget = input.nextDouble();
        input.nextLine();

        Customer customer = new Customer(agencyName, location, name, email, budget, number);

        System.out.println();
        System.out.println("Available Cruises:");

        Cruise cruise1 = new Cruise(agencyName, location, "Mediterranean", "June 10, 2026", 1500);
        Cruise cruise2 = new Cruise(agencyName, location, "Caribbean", "July 5, 2026", 1200);

        cruise1.showCruise();
        cruise2.showCruise();

        System.out.println();
        System.out.print("Enter 1 or 2 to choose a cruise: ");
        int choice = input.nextInt();
        input.nextLine();

        Cruise selectedCruise;

        if (choice == 1) {
            selectedCruise = cruise1;
            System.out.println("You chose the first cruise.");
        } else {
            selectedCruise = cruise2;
            System.out.println("You chose the second cruise.");
        }

        System.out.println();
        System.out.println("Cabin options:");
        System.out.println("1 - Inside ($100)");
        System.out.println("2 - Ocean View ($200)");
        System.out.println("3 - Balcony ($300)");

        System.out.print("Choose cabin: ");
        int cabinChoice = input.nextInt();
        input.nextLine();

        Cabin selectedCabin;

        if (cabinChoice == 1) {
            selectedCabin = new Cabin(agencyName, location, "Inside", 100);
        } else if (cabinChoice == 2) {
            selectedCabin = new Cabin(agencyName, location, "Ocean View", 200);
        } else {
            selectedCabin = new Cabin(agencyName, location, "Balcony", 300);
        }

        System.out.println();
        System.out.println("Travel Packages:");
        System.out.println("1 - Basic");
        System.out.println("2 - Adventure (+200)");

        System.out.print("Choose package: ");
        int packageChoice = input.nextInt();
        input.nextLine();

        TravelPackage selectedPackage;

        if (packageChoice == 1) {
            selectedPackage = new TravelPackage(agencyName, location, "Basic", 0);
        } else {
            selectedPackage = new TravelPackage(agencyName, location, "Adventure", 200);
        }

        System.out.println();
        System.out.println("Creating booking...");

        Booking booking = new Booking(customer, selectedCruise, selectedCabin, selectedPackage);

        System.out.println();
        booking.showBooking();

        System.out.println();
        System.out.println("Processing payment...");

        Payment payment = new Payment(agencyName, location, booking.getTotal(), "Credit Card");
        payment.pay();

        System.out.println();
        System.out.println("Booking finished.");
        System.out.println("Thank you for using MILIZ Cruise Agency.");

        input.close();
    }
}