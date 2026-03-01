// ===== Strategy Pattern: Travel Booking =====

interface ICostCalculationStrategy {
    double calculate(double distance, int passengers, String serviceClass, double discount);
}

// ===== Concrete Strategies =====

class PlaneStrategy implements ICostCalculationStrategy {
    @Override
    public double calculate(double distance, int passengers, String serviceClass, double discount) {
        double pricePerKm = serviceClass.equalsIgnoreCase("business") ? 1.5 : 1.0;
        double total = distance * pricePerKm * passengers;
        return total - total * discount;
    }
}

class TrainStrategy implements ICostCalculationStrategy {
    @Override
    public double calculate(double distance, int passengers, String serviceClass, double discount) {
        double pricePerKm = serviceClass.equalsIgnoreCase("business") ? 0.9 : 0.6;
        double total = distance * pricePerKm * passengers;
        return total - total * discount;
    }
}

class BusStrategy implements ICostCalculationStrategy {
    @Override
    public double calculate(double distance, int passengers, String serviceClass, double discount) {
        double total = distance * 0.4 * passengers;
        return total - total * discount;
    }
}

// ===== Context =====

class TravelBookingContext {
    private ICostCalculationStrategy strategy;

    public void setStrategy(ICostCalculationStrategy strategy) {
        this.strategy = strategy;
    }

    public double calculatePrice(double distance, int passengers, String serviceClass, double discount) {
        if (strategy == null)
            throw new IllegalStateException("Strategy not selected");
        return strategy.calculate(distance, passengers, serviceClass, discount);
    }
}

public class domashzad61 {
    public static void main(String[] args) {

        TravelBookingContext context = new TravelBookingContext();

        context.setStrategy(new PlaneStrategy());
        System.out.println("Plane: " +
                context.calculatePrice(1000, 2, "business", 0.1));

        context.setStrategy(new TrainStrategy());
        System.out.println("Train: " +
                context.calculatePrice(1000, 2, "economy", 0.05));

        context.setStrategy(new BusStrategy());
        System.out.println("Bus: " +
                context.calculatePrice(500, 3, "economy", 0));
    }
}