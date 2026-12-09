package com.freshmart.model;

import com.freshmart.observer.E314978_OrderObserver;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class E314978_Customer implements E314978_OrderObserver {
    private final String nic;
    private String fullName;
    private String contactNumber;
    private String deliveryAddress;
    private String email;
    private final List<E314978_Order> orderHistory = new ArrayList<>();
    private final List<String> notifications = new ArrayList<>();

    public E314978_Customer(String nic, String fullName, String contactNumber,
                             String deliveryAddress, String email) {
        this.nic = nic;
        this.fullName = fullName;
        this.contactNumber = contactNumber;
        this.deliveryAddress = deliveryAddress;
        this.email = email;
    }

    @Override
    public void update(E314978_Order order, String message) {
        String notification = "[" + order.getOrderId() + "] " + message;
        notifications.add(notification);
        System.out.println("  >> Notification sent to " + fullName + " (" + email + ", "
                + contactNumber + "): " + notification);
    }

    public void addOrder(E314978_Order order) {
        orderHistory.add(order);
    }

    public List<E314978_Order> getOrderHistory() {
        return Collections.unmodifiableList(orderHistory);
    }

    public List<String> getNotifications() {
        return Collections.unmodifiableList(notifications);
    }

    public String getNic() { return nic; }
    public String getFullName() { return fullName; }
    public String getContactNumber() { return contactNumber; }
    public String getDeliveryAddress() { return deliveryAddress; }
    public String getEmail() { return email; }

    public void setFullName(String fullName) { this.fullName = fullName; }
    public void setContactNumber(String contactNumber) { this.contactNumber = contactNumber; }
    public void setDeliveryAddress(String deliveryAddress) { this.deliveryAddress = deliveryAddress; }
    public void setEmail(String email) { this.email = email; }

    @Override
    public String toString() {
        return "NIC              : " + nic + "\n" +
               "Full name        : " + fullName + "\n" +
               "Contact number   : " + contactNumber + "\n" +
               "Delivery address : " + deliveryAddress + "\n" +
               "Email            : " + email;
    }
}
