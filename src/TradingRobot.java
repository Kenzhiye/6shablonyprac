public class TradingRobot implements IObserver {

    private double buyThreshold;

    public TradingRobot(double threshold) {
        this.buyThreshold = threshold;
    }

    public void update(String stockName, double price) {

        if (price < buyThreshold)
            System.out.println("Robot buys " + stockName);
        else
            System.out.println("Robot ignores " + stockName);
    }
}