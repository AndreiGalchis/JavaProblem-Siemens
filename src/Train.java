public class Train {
    private String id;
    private int totalSeats;
    private boolean isDelayed;

    public Train(String id, int totalSeats) {
        this.id = id;
        this.totalSeats = totalSeats;
        this.isDelayed = false;
    }

    public String getId() { return id; }
    public int getTotalSeats() { return totalSeats; }
    public boolean isDelayed() { return isDelayed; }

    public void setDelayed(boolean delayed) {
        this.isDelayed = delayed;
    }
}