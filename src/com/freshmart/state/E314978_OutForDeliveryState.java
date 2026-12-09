package com.freshmart.state;

import com.freshmart.model.E314978_FreshMartException;
import com.freshmart.model.E314978_Order;

public class E314978_OutForDeliveryState implements E314978_OrderState {

    @Override
    public void dispatch(E314978_Order order) {
        throw new E314978_FreshMartException("Order " + order.getOrderId() + " is already Out for Delivery.");
    }

    @Override
    public void deliver(E314978_Order order) {
        order.changeState(new E314978_DeliveredState());
    }

    @Override
    public void cancel(E314978_Order order) {
        throw new E314978_FreshMartException("Order " + order.getOrderId()
                + " is Out for Delivery and can no longer be cancelled.");
    }

    @Override
    public boolean canCancel() {
        return false;
    }

    @Override
    public String getStatusName() {
        return "Out for Delivery";
    }
}
