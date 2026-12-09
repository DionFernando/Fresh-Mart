package com.freshmart.observer;

public interface E314978_OrderSubject {
    void attach(E314978_OrderObserver observer);
    void detach(E314978_OrderObserver observer);
    void notifyObservers(String message);
}
