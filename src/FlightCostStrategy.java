public class FlightCostStrategy implements ICostCalculationStrategy {

    public double calculateCost(BookingRequest request) {

        double base = request.distance * 0.5;

        if (request.isBusinessClass)
            base *= 1.5;

        if (request.hasLuggage)
            base += 30;

        if (request.hasDiscount)
            base *= 0.8;

        return base * request.passengers;
    }
}