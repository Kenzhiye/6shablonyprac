public class TrainCostStrategy implements ICostCalculationStrategy {

    public double calculateCost(BookingRequest request) {

        double base = request.distance * 0.3;

        if (request.isBusinessClass)
            base *= 1.3;

        if (request.hasDiscount)
            base *= 0.85;

        return base * request.passengers;
    }
}