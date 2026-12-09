package com.freshmart.observer;

import com.freshmart.model.E314978_Order;

public interface E314978_OrderObserver {
    void update(E314978_Order order, String message);
}
