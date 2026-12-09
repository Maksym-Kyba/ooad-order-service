package ua.edu.ucu.apps.orders.order;

/** Logs order status changes to the console. */
public class LoggingOrderObserver implements OrderObserver {
    @Override
    public void update(Order order, OrderStatus status) {
        System.out.println("Order #" + order.getId() + ": " + status);
    }
}
