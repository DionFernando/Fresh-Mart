package com.freshmart.state;

import com.freshmart.model.E314978_FreshMartException;
import com.freshmart.model.E314978_Order;

public class E314978_CancelledState implements E314978_OrderState {

    @Override
    public void dispatch(E314978_Order order) {
        throw new E314978_FreshMartException("Order " + order.getOrderId() + " was cancelled and cannot be dispatched.");
    }

    @Override
    public void deliver(E314978_Order order) {
        throw new E314978_FreshMartException("Order " + order.getOrderId() + " was cancelled and cannot be delivered.");
    }

    @Override
    public void cancel(E314978_Order order) {
        throw new E314978_FreshMartException("Order " + order.getOrderId() + " is already cancelled.");
    }

    @Override
    public boolean canCancel() {
        return false;
    }

    @Override
    public String getStatusName() {
        return "Cancelled";
    }
}
