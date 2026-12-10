package com.freshmart.decorator;

import com.freshmart.model.E314978_Category;
import com.freshmart.strategy.E314978_PricingStrategy;

public class E314978_TaxDecorator extends E314978_BillDecorator {

    public E314978_TaxDecorator(E314978_BillComponent wrappedBill, E314978_BillingContext context) {
        super(wrappedBill, context);
    }

    @Override
    public double getAdjustment() {
        double tax = 0;
        for (E314978_Category category : context.getSubtotalsByCategory().keySet()) {
            double taxableAmount = context.getSubtotalsByCategory().get(category)
                    - context.getDiscountFor(category);
            tax += context.strategyFor(category).calculateTax(taxableAmount);
        }
        E314978_PricingStrategy delivery = context.getDeliveryStrategy();
        tax += delivery.calculateTax(delivery.getDeliveryFee());
        return tax;
    }

    @Override
    public String getLabel() {
        StringBuilder label = new StringBuilder("Tax (");
        boolean first = true;
        for (E314978_Category category : context.getSubtotalsByCategory().keySet()) {
            if (!first) {
                label.append(", ");
            }
            label.append(category).append(" ")
                 .append(Math.round(context.strategyFor(category).getTaxRate() * 100)).append("%");
            first = false;
        }
        return label.append(")").toString();
    }
}
