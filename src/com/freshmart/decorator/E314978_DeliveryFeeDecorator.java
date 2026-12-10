package com.freshmart.decorator;

public class E314978_DeliveryFeeDecorator extends E314978_BillDecorator {

    public E314978_DeliveryFeeDecorator(E314978_BillComponent wrappedBill, E314978_BillingContext context) {
        super(wrappedBill, context);
    }

    @Override
    public double getAdjustment() {
        return context.getDeliveryStrategy().getDeliveryFee();
    }

    @Override
    public String getLabel() {
        return "Delivery fee (" + context.getDeliveryStrategy().getCategory() + ")";
    }
}
