package ru.rotorino.shmal.hw37;
public class DeliveryQuote {
    private final String carrierName, errorMessage; private final boolean available; private final double price; private final int estimatedDays;
    public DeliveryQuote(String carrierName, boolean available, double price, int estimatedDays, String errorMessage) { this.carrierName = carrierName; this.available = available; this.price = price; this.estimatedDays = estimatedDays; this.errorMessage = errorMessage; }
    public String getCarrierName() { return carrierName; } public boolean isAvailable() { return available; } public double getPrice() { return price; } public int getEstimatedDays() { return estimatedDays; } public String getErrorMessage() { return errorMessage; }
    @Override public String toString() { return available ? String.format(java.util.Locale.ROOT, "%s: %.2f, %d дн.", carrierName, price, estimatedDays) : carrierName + ": недоступно (" + errorMessage + ")"; }
}
