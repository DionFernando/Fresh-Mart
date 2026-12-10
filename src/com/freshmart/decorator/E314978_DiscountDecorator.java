package com.freshmart.decorator;

import com.freshmart.model.E314978_Category;

public class E314978_DiscountDecorator extends E314978_BillDecorator {

    public E314978_DiscountDecorator(E314978_BillComponent wrappedBill, E314978_BillingContext context) {
        super(wrappedBill, context);
    }

    @Override
    public double getAdjustment() {
        double discount = 0;
        for (E314978_Category category : context.getSubtotalsByCategory().keySet()) {
            discount += context.getDiscountFor(category);
        }
        return -discount;
    }

    @Override
    public String getLabel() {
        if (!context.isDiscountEligible()) {
            return "Discount (not eligible - order not over LKR 10,000)";
        }
        StringBuilder label = new StringBuilder("Discount (");
        boolean first = true;
        for (E314978_Category category : context.getSubtotalsByCategory().keySet()) {
            if (!first) {
                label.append(", ");
            }
            label.append(category).append(" ")
                 .append(Math.round(context.strategyFor(category).getDiscountRate() * 100)).append("%");
            first = false;
        }
        return label.append(")").toString();
    }
}
