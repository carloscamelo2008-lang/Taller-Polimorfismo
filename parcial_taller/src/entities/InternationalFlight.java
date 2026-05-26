package entities;

public class InternationalFlight extends Flight {
    private String destinationCountry;
    private boolean requiresVisa;
    private double internationalTax;

    public InternationalFlight(String code, String origin, String destination, String date, String departureTime, String arrivalTime, int totalCapacity, double basePrice, String destinationCountry, boolean requiresVisa, double internationalTax) {
        super(code, origin, destination, date, departureTime, arrivalTime, totalCapacity, basePrice);
        this.destinationCountry = destinationCountry;
        this.requiresVisa = requiresVisa;
        this.internationalTax = internationalTax;
    }

    @Override
    public double calculateFinalPrice() {
        return getBasePrice() + internationalTax;
    }

    public String getDestinationCountry() {
        return destinationCountry;
    }

    public void setDestinationCountry(String destinationCountry) {
        this.destinationCountry = destinationCountry;
    }

    public boolean isRequiresVisa() {
        return requiresVisa;
    }

    public void setRequiresVisa(boolean requiresVisa) {
        this.requiresVisa = requiresVisa;
    }

    public double getInternationalTax() {
        return internationalTax;
    }

    public void setInternationalTax(double internationalTax) {
        this.internationalTax = internationalTax;
    }

    @Override
    public String toString() {
        return "InternationalFlight{" +
                "destinationCountry='" + destinationCountry + '\'' +
                ", requiresVisa=" + requiresVisa +
                ", internationalTax=" + internationalTax +
                "} " + super.toString();
    }
}