public class BookingRequest {

    public double distance;
    public int passengers;
    public boolean isBusinessClass;
    public boolean hasDiscount;
    public boolean hasLuggage;

    public BookingRequest(double distance, int passengers,
                          boolean isBusinessClass,
                          boolean hasDiscount,
                          boolean hasLuggage) {

        this.distance = distance;
        this.passengers = passengers;
        this.isBusinessClass = isBusinessClass;
        this.hasDiscount = hasDiscount;
        this.hasLuggage = hasLuggage;
    }
}