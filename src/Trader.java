public class Trader implements IObserver {

    private String name;

    public Trader(String name) {
        this.name = name;
    }

    public void update(String stockName, double price) {
        System.out.println(name + " notified: " +
                stockName + " price = " + price);
    }
}