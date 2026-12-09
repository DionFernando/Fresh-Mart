package com.freshmart.model;

import com.freshmart.observer.E314978_OrderObserver;
import com.freshmart.observer.E314978_OrderSubject;
import com.freshmart.state.E314978_OrderState;
import com.freshmart.state.E314978_PlacedState;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class E314978_Order implements E314978_OrderSubject {
    private static int nextOrderNumber = 1001;

    private final String orderId;
    private final E314978_Customer customer;
    private final List<E314978_OrderItem> items;
    private final LocalDate deliveryDate;
    private final E314978_TimeSlot timeSlot;
    private final LocalDateTime createdAt;
    private E314978_OrderState state;
    private final List<E314978_OrderObserver> observers = new ArrayList<>();

    public E314978_Order(E314978_Customer customer, List<E314978_OrderItem> items,
                          LocalDate deliveryDate, E314978_TimeSlot timeSlot,
                          E314978_OrderState initialState) {
        this.orderId = "ORD-" + (nextOrderNumber++);
        this.customer = customer;
        this.items = new ArrayList<>(items);
        this.deliveryDate = deliveryDate;
        this.timeSlot = timeSlot;
        this.createdAt = LocalDateTime.now();
        this.state = initialState != null ? initialState : new E314978_PlacedState();
    }

    public void dispatch() {
        state.dispatch(this);
    }

    public void deliver() {
        state.deliver(this);
    }

    public void cancel() {
        state.cancel(this);
    }

    public boolean canBeCancelled() {
        return state.canCancel();
    }

    public void changeState(E314978_OrderState newState) {
        String oldStatus = state.getStatusName();
        this.state = newState;
        notifyObservers("Order status changed from '" + oldStatus + "' to '"
                + newState.getStatusName() + "'.");
    }

    public String getStatus() {
        return state.getStatusName();
    }

    public E314978_OrderState getState() {
        return state;
    }

    @Override
    public void attach(E314978_OrderObserver observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    @Override
    public void detach(E314978_OrderObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(String message) {
        for (E314978_OrderObserver observer : observers) {
            observer.update(this, message);
        }
    }

    public String getOrderId() { return orderId; }
    public E314978_Customer getCustomer() { return customer; }
    public List<E314978_OrderItem> getItems() { return Collections.unmodifiableList(items); }
    public LocalDate getDeliveryDate() { return deliveryDate; }
    public E314978_TimeSlot getTimeSlot() { return timeSlot; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public double getProductTotal() {
        double total = 0;
        for (E314978_OrderItem item : items) {
            total += item.getLineTotal();
        }
        return total;
    }

    @Override
    public String toString() {
        return String.format("%-9s %-12s %-26s %3d item(s)  LKR %10.2f   %s",
                orderId, deliveryDate, timeSlot, items.size(), getProductTotal(), getStatus());
    }

    public static String tableHeader() {
        return String.format("%-9s %-12s %-26s %11s  %14s   %s",
                "Order ID", "Delivery", "Time slot", "Items", "Product total", "Status");
    }
}
