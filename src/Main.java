import java.time.LocalTime;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TicketingSystem system = new TicketingSystem();
        Scanner scanner = new Scanner(System.in);

        Station cluj = new Station("Cluj");
        Station bucuresti = new Station("Bucuresti");
        Station brasov = new Station("Brasov");

        system.addStation(cluj);
        system.addStation(bucuresti);
        system.addStation(brasov);

        Train t1 = new Train("TRN-1", 100);
        Train t2 = new Train("TRN-2", 50);
        Train t3 = new Train("TRN-3", 50);

        system.addTrain(t1);
        system.addTrain(t2);
        system.addTrain(t3);

        system.addRoute(new Route(cluj, bucuresti, LocalTime.of(8, 0), LocalTime.of(16, 0), t1));

        system.addRoute(new Route(cluj, brasov, LocalTime.of(10, 0), LocalTime.of(14, 0), t2));
        system.addRoute(new Route(brasov, bucuresti, LocalTime.of(15, 0), LocalTime.of(18, 0), t3));

        while (true) {
            System.out.println("1. Search Routes (inludes chngeovers)");
            System.out.println("2. Book direct ticket");
            System.out.println("3. ADMIN: Show all bookings");
            System.out.println("4. ADMIN: Mark train delayed");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                System.out.print("From: "); String src = scanner.nextLine();
                System.out.print("To: "); String dest = scanner.nextLine();
                system.searchRoutes(src, dest);
            } else if (choice.equals("2")) {
                System.out.print("Email: "); String email = scanner.nextLine();
                System.out.print("From: "); String src = scanner.nextLine();
                System.out.print("To: "); String dest = scanner.nextLine();
                System.out.print("Tickets: "); int qty = Integer.parseInt(scanner.nextLine());
                system.bookDirectTicket(email, src, dest, qty);
            } else if (choice.equals("3")) {
                system.showAllBookings();
            } else if (choice.equals("4")) {
                System.out.print("Train ID: "); String trainId = scanner.nextLine();
                system.delayTrain(trainId);
            } else if (choice.equals("5")) {
                break;
            }
        }
        scanner.close();
    }
}