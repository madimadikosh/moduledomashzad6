import java.util.*;

// ===== Observer Interfaces =====

interface IObserver {
    void update(String stock, double price);
}

interface ISubject {
    void subscribe(String stock, IObserver observer);
    void unsubscribe(String stock, IObserver observer);
    void notifyObservers(String stock, double price);
}

// ===== Subject =====

class StockExchange implements ISubject {

    private final Map<String, List<IObserver>> observers = new HashMap<>();

    @Override
    public void subscribe(String stock, IObserver observer) {
        observers.computeIfAbsent(stock, k -> new ArrayList<>()).add(observer);
    }

    @Override
    public void unsubscribe(String stock, IObserver observer) {
        List<IObserver> list = observers.get(stock);
        if (list != null) list.remove(observer);
    }

    @Override
    public void notifyObservers(String stock, double price) {
        List<IObserver> list = observers.get(stock);
        if (list != null) {
            for (IObserver o : list) {
                o.update(stock, price);
            }
        }
    }

    public void changePrice(String stock, double price) {
        System.out.println("\n📊 " + stock + " price updated: " + price);
        notifyObservers(stock, price);
    }
}

// ===== Observers =====

class Trader implements IObserver {
    private final String name;

    public Trader(String name) {
        this.name = name;
    }

    @Override
    public void update(String stock, double price) {
        System.out.println("👤 Trader " + name + " sees " + stock + ": " + price);
    }
}

class TradingRobot implements IObserver {
    private final double buyLimit;

    public TradingRobot(double buyLimit) {
        this.buyLimit = buyLimit;
    }

    @Override
    public void update(String stock, double price) {
        if (price < buyLimit) {
            System.out.println("🤖 Robot buys " + stock + " at " + price);
        }
    }
}

public class domashzad62 {
    public static void main(String[] args) {

        StockExchange exchange = new StockExchange();

        Trader trader = new Trader("Alex");
        TradingRobot robot = new TradingRobot(100);

        exchange.subscribe("AAPL", trader);
        exchange.subscribe("AAPL", robot);

        exchange.changePrice("AAPL", 120);
        exchange.changePrice("AAPL", 90);
    }
}