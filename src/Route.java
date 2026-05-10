import java.time.LocalTime;

public class Route {
    private Station source;
    private Station destination;
    private LocalTime departureTime;
    private LocalTime arrivalTime;
    private Train train;
    private int bookedSeats;

    public Route(Station source, Station destination, LocalTime departureTime, LocalTime arrivalTime, Train train) {
        this.source = source;
        this.destination = destination;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.train = train;
        this.bookedSeats = 0;
    }

    public Station getSource() { return source; }
    public Station getDestination() { return destination; }
    public LocalTime getDepartureTime() { return departureTime; }
    public LocalTime getArrivalTime() { return arrivalTime; }
    public Train getTrain() { return train; }

    public int getAvailableSeats() {
        return train.getTotalSeats() - bookedSeats;
    }

    public boolean bookSeats(int numberOfSeats) {
        if (getAvailableSeats() >= numberOfSeats) {
            bookedSeats += numberOfSeats;
            return true;
        }
        return false;
    }
}