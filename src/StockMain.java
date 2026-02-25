public class StockMain {

    public static void main(String[] args) {

        StockExchange exchange = new StockExchange();

        exchange.addStock("AAPL", 150);
        exchange.addStock("GOOG", 2000);

        Trader trader1 = new Trader("Alice");
        TradingRobot robot = new TradingRobot(160);

        exchange.subscribe("AAPL", trader1);
        exchange.subscribe("AAPL", robot);

        exchange.changePrice("AAPL", 155);
        exchange.changePrice("AAPL", 140);
    }
}