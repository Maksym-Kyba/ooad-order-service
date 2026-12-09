package ua.edu.ucu.apps.orders.payment;

public class CreditCardPaymentStrategy implements Payment {
    private final boolean valid;
    private double charged;

    public CreditCardPaymentStrategy(String cardNumber) {
        valid = isValid(cardNumber);
    }

    private static boolean isValid(String number) {
        if (number == null) return false;
        String digits = number.replace(" ", "");
        if (!digits.matches("[0-9]{16}")) return false;
        int sum = 0;
        for (int i = digits.length() - 1; i >= 0; i--) {
            int digit = digits.charAt(i) - '0';
            if ((digits.length() - 1 - i) % 2 == 1) {
                digit *= 2;
                if (digit > 9) digit -= 9;
            }
            sum += digit;
        }
        return sum % 10 == 0;
    }

    @Override
    public boolean pay(double amount) {
        if (!valid || !Double.isFinite(amount) || amount <= 0) return false;
        charged += amount;
        return true;
    }

    public double getCharged() { return charged; }
}
