import java.util.List;

public class Booking {
    private String customerEmail;
    private List<Route> legs;
    private int ticketsBought;

    public Booking(String customerEmail, List<Route> legs, int ticketsBought) {
        this.customerEmail = customerEmail;
        this.legs = legs;
        this.ticketsBought = ticketsBought;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public List<Route> getLegs() {
        return legs;
    }

    public void printBookingDetails() {
        System.out.println("\n--- Booking for: " + customerEmail + " ---");
        System.out.println("Tickets: " + ticketsBought);
        for (int i = 0; i < legs.size(); i++) {
            Route r = legs.get(i);
            System.out.println("Leg " + (i + 1) + ": " + r.getSource().getName() + " ---> " + r.getDestination().getName());
            System.out.println("  Train: " + r.getTrain().getId() + " | Departs: " + r.getDepartureTime() + " | Arrives: " + r.getArrivalTime());
            if (r.getTrain().isDelayed()) {
                System.out.println("  *** WARNING: This train is delayed! ***");
            }
        }
        System.out.println("----------------------------------------");
    }
}