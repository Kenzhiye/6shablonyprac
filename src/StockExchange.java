import java.util.*;

public class StockExchange implements ISubject {

    private Map<String, Double> stocks = new HashMap<>();
    private Map<String, List<IObserver>> observers = new HashMap<>();

    public void addStock(String name, double price) {
        stocks.put(name, price);
        observers.put(name, new ArrayList<>());
    }

    public void changePrice(String name, double newPrice) {
        stocks.put(name, newPrice);
        notifyObservers(name);
    }

    public void subscribe(String stockName, IObserver observer) {
        observers.get(stockName).add(observer);
    }

    public void unsubscribe(String stockName, IObserver observer) {
        observers.get(stockName).remove(observer);
    }

    public void notifyObservers(String stockName) {
        for (IObserver o : observers.get(stockName))
            o.update(stockName, stocks.get(stockName));
    }
}