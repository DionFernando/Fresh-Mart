package com.freshmart.strategy;

import com.freshmart.model.E314978_Category;

public class E314978_VegetablesPricingStrategy implements E314978_PricingStrategy {

    @Override
    public E314978_Category getCategory() {
        return E314978_Category.VEGETABLES;
    }

    @Override
    public double getDeliveryFee() {
        return 300;
    }

    @Override
    public double getMinimumOrderValue() {
        return 2000;
    }

    @Override
    public double getDiscountRate() {
        return 0.05;
    }

    @Override
    public double getTaxRate() {
        return 0.05;
    }
}
