package com.freshmart.state;

import com.freshmart.model.E314978_FreshMartException;
import com.freshmart.model.E314978_Order;

public class E314978_DeliveredState implements E314978_OrderState {

    @Override
    public void dispatch(E314978_Order order) {
        throw new E314978_FreshMartException("Order " + order.getOrderId() + " has already been delivered.");
    }

    @Override
    public void deliver(E314978_Order order) {
        throw new E314978_FreshMartException("Order " + order.getOrderId() + " has already been delivered.");
    }

    @Override
    public void cancel(E314978_Order order) {
        throw new E314978_FreshMartException("Order " + order.getOrderId()
                + " has been delivered and cannot be cancelled.");
    }

    @Override
    public boolean canCancel() {
        return false;
    }

    @Override
    public String getStatusName() {
        return "Delivered";
    }
}
