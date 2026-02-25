public class TravelMain {

    public static void main(String[] args) {

        TravelBookingContext context = new TravelBookingContext();

        BookingRequest request =
                new BookingRequest(1200, 2, true, true, true);

        context.setStrategy(new FlightCostStrategy());
        System.out.println("Flight cost: " + context.calculate(request));

        context.setStrategy(new TrainCostStrategy());
        System.out.println("Train cost: " + context.calculate(request));

        context.setStrategy(new BusCostStrategy());
        System.out.println("Bus cost: " + context.calculate(request));
    }
}