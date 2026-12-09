package ua.edu.ucu.apps.orders.order;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import ua.edu.ucu.apps.orders.delivery.Delivery;
import ua.edu.ucu.apps.orders.payment.Payment;

public class Order {
    private static final AtomicLong NEXT_ID = new AtomicLong();
    private final long id = NEXT_ID.getAndIncrement();
    private final List<Item> items = new ArrayList<>();
    private final List<OrderObserver> observers = new ArrayList<>();
    private Payment payment;
    private Delivery delivery;
    private OrderStatus status = OrderStatus.NEW;
    private String trackingNote;

    public long getId() { return id; }
    public void addItem(Item item) { items.add(item); }
    public void removeItem(Item item) { items.remove(item); }
    public List<Item> getItems() { return List.copyOf(items); }
    public void setPaymentStrategy(Payment payment) { this.payment = payment; }
    public void setDeliveryStrategy(Delivery delivery) { this.delivery = delivery; }
    public double calculateTotalPrice() {
        return items.stream().mapToDouble(Item::price).sum();
    }
    public OrderStatus getStatus() { return status; }
    public String getTrackingNote() { return trackingNote; }
    public void subscribe(OrderObserver observer) { observers.add(observer); }
    public void unsubscribe(OrderObserver observer) { observers.remove(observer); }

    private void changeStatus(OrderStatus next) {
        if (status == next) return;
        status = next;
        for (OrderObserver observer : List.copyOf(observers)) {
            observer.update(this, next);
        }
    }

    public boolean processOrder() {
        if (payment == null || delivery == null || items.isEmpty()) {
            throw new IllegalStateException("Items, payment and delivery are required");
        }
        trackingNote = null;
        if (!payment.pay(calculateTotalPrice())) {
            changeStatus(OrderStatus.PAYMENT_FAILED);
            return false;
        }
        changeStatus(OrderStatus.PAID);
        trackingNote = delivery.deliver(getItems());
        changeStatus(OrderStatus.SHIPPED);
        return true;
    }
}
