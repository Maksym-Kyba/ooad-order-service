package ua.edu.ucu.apps.orders.payment;

public class PayPalPaymentStrategy implements Payment {
    private final boolean valid;
    private double charged;

    public PayPalPaymentStrategy(String email) {
        valid = email != null && email.matches("[^\\s@]+@[^\\s@.]+(?:\\.[^\\s@.]+)+");
    }

    @Override
    public boolean pay(double amount) {
        if (!valid || !Double.isFinite(amount) || amount <= 0) return false;
        charged += amount;
        return true;
    }

    public double getCharged() { return charged; }
}
