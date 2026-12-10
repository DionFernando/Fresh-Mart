package com.freshmart.decorator;

public class E314978_BillLine {
    private final String label;
    private final double amount;

    public E314978_BillLine(String label, double amount) {
        this.label = label;
        this.amount = amount;
    }

    public String getLabel() { return label; }
    public double getAmount() { return amount; }
}
