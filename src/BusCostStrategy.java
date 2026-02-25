public class BusCostStrategy implements ICostCalculationStrategy {

    public double calculateCost(BookingRequest request) {

        double base = request.distance * 0.2;

        if (request.hasDiscount)
            base *= 0.9;

        return base * request.passengers;
    }
}