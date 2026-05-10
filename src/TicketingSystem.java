import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TicketingSystem {
    private List<Station> stations = new ArrayList<>();
    private List<Train> trains = new ArrayList<>();
    private List<Route> routes = new ArrayList<>();
    private List<Booking> bookings = new ArrayList<>();

    public void addStation(Station s) { stations.add(s); }
    public void addTrain(Train t) { trains.add(t); }
    public void addRoute(Route r) { routes.add(r); }

    public void searchRoutes(String srcName, String destName) {
        System.out.println("\n--- Searching routes from " + srcName + " to " + destName + " ---");
        boolean found = false;

        for (Route r : routes) {
            if (r.getSource().getName().equalsIgnoreCase(srcName) && r.getDestination().getName().equalsIgnoreCase(destName)) {
                System.out.println("[DIRECT] Departs: " + r.getDepartureTime() + " | Arrives: " + r.getArrivalTime() + " | Train: " + r.getTrain().getId() + " | Seats: " + r.getAvailableSeats());
                found = true;
            }
        }

        if (!found) {
            for (Route leg1 : routes) {
                if (leg1.getSource().getName().equalsIgnoreCase(srcName)) {
                    for (Route leg2 : routes) {
                        if (leg2.getSource().getName().equalsIgnoreCase(leg1.getDestination().getName()) &&
                                leg2.getDestination().getName().equalsIgnoreCase(destName) &&
                                leg2.getDepartureTime().isAfter(leg1.getArrivalTime())) {

                            System.out.println("[CHANGEOVER via " + leg1.getDestination().getName() + "]");
                            System.out.println("  Leg 1: " + leg1.getSource().getName() + " ---> " + leg1.getDestination().getName() + " | Departs: " + leg1.getDepartureTime() + " | Arrives: " + leg1.getArrivalTime() + " | Train: " + leg1.getTrain().getId());
                            System.out.println("  Leg 2: " + leg2.getSource().getName() + " ---> " + leg2.getDestination().getName() + " | Departs: " + leg2.getDepartureTime() + " | Arrives: " + leg2.getArrivalTime() + " | Train: " + leg2.getTrain().getId());
                            found = true;
                        }
                    }
                }
            }
        }

        if (!found) {
            System.out.println("Error: No valid routes (direct or with change) found between these stations.");
        }
    }

    public void bookDirectTicket(String email, String source, String destination, int quantity) {
        for (Route r : routes) {
            if (r.getSource().getName().equalsIgnoreCase(source) && r.getDestination().getName().equalsIgnoreCase(destination)) {
                if (r.bookSeats(quantity)) {
                    Booking newBooking = new Booking(email, Arrays.asList(r), quantity);
                    bookings.add(newBooking);
                    sendMockEmail(email, "Confirmation: Booked " + quantity + " ticket(s) from " + source + " to " + destination + ".");
                    return;
                } else {
                    System.out.println("Error: Not enough seats");
                    return;
                }
            }
        }
        System.out.println("Error: Direct route not found. Note: Changeover booking must be done leg by leg in this version.");
    }

    public void delayTrain(String trainId) {
        for (Train t : trains) {
            if (t.getId().equalsIgnoreCase(trainId)) {
                t.setDelayed(true);
                System.out.println("Admin: Train " + trainId + " marked as delayed");
                notifyCustomersOfDelay(t);
                return;
            }
        }
        System.out.println("Admin Error: Train not found.");
    }

    private void notifyCustomersOfDelay(Train delayedTrain) {
        for (Booking b : bookings) {
            for (Route r : b.getLegs()) {
                if (r.getTrain().getId().equalsIgnoreCase(delayedTrain.getId())) {
                    sendMockEmail(b.getCustomerEmail(), "ALERT: Your train " + delayedTrain.getId() + " is currently delayed.");
                    break;
                }
            }
        }
    }

    private void sendMockEmail(String to, String message) {
        System.out.println("\n[EMAIL SENT TO: " + to + "]");
        System.out.println("Message: " + message);
        System.out.println("--------------------------------");
    }

    public void showAllBookings() {
        if (bookings.isEmpty()) System.out.println("No bookings yet.");
        for (Booking b : bookings) b.printBookingDetails();
    }
}