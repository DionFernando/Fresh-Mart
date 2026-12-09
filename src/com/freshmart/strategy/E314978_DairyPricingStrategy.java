package com.freshmart.strategy;

import com.freshmart.model.E314978_Category;

public class E314978_DairyPricingStrategy implements E314978_PricingStrategy {

    @Override
    public E314978_Category getCategory() {
        return E314978_Category.DAIRY;
    }

    @Override
    public double getDeliveryFee() {
        return 400;
    }

    @Override
    public double getMinimumOrderValue() {
        return 3000;
    }

    @Override
    public double getDiscountRate() {
        return 0.08;
    }

    @Override
    public double getTaxRate() {
        return 0.08;
    }
}
