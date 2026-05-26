package entities;

public class DomesticFlight extends Flight {
    private double estimatedDuration;
    private boolean includesFood;

    public DomesticFlight(String code, String origin, String destination, String date, String departureTime, String arrivalTime, int totalCapacity, double basePrice, double estimatedDuration, boolean includesFood) {
        super(code, origin, destination, date, departureTime, arrivalTime, totalCapacity, basePrice);
        this.estimatedDuration = estimatedDuration;
        this.includesFood = includesFood;
    }

    @Override
    public double calculateFinalPrice() {
        return getBasePrice();
    }

    public double getEstimatedDuration() {
        return estimatedDuration;
    }

    public void setEstimatedDuration(double estimatedDuration) {
        this.estimatedDuration = estimatedDuration;
    }

    public boolean isIncludesFood() {
        return includesFood;
    }

    public void setIncludesFood(boolean includesFood) {
        this.includesFood = includesFood;
    }

    @Override
    public String toString() {
        return "DomesticFlight{" +
                "estimatedDuration=" + estimatedDuration +
                ", includesFood=" + includesFood +
                "} " + super.toString();
    }
}