package com.freshmart.decorator;

import java.util.List;

public abstract class E314978_BillDecorator implements E314978_BillComponent {
    protected final E314978_BillComponent wrappedBill;
    protected final E314978_BillingContext context;

    protected E314978_BillDecorator(E314978_BillComponent wrappedBill, E314978_BillingContext context) {
        this.wrappedBill = wrappedBill;
        this.context = context;
    }

    public abstract double getAdjustment();

    public abstract String getLabel();

    @Override
    public double getAmount() {
        return wrappedBill.getAmount() + getAdjustment();
    }

    @Override
    public List<E314978_BillLine> getBreakdown() {
        List<E314978_BillLine> lines = wrappedBill.getBreakdown();
        lines.add(new E314978_BillLine(getLabel(), getAdjustment()));
        return lines;
    }
}
