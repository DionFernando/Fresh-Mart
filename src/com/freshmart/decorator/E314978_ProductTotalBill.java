package com.freshmart.decorator;

import java.util.ArrayList;
import java.util.List;

public class E314978_ProductTotalBill implements E314978_BillComponent {
    private final E314978_BillingContext context;

    public E314978_ProductTotalBill(E314978_BillingContext context) {
        this.context = context;
    }

    @Override
    public double getAmount() {
        return context.getProductTotal();
    }

    @Override
    public List<E314978_BillLine> getBreakdown() {
        List<E314978_BillLine> lines = new ArrayList<>();
        lines.add(new E314978_BillLine("Product total", getAmount()));
        return lines;
    }
}
