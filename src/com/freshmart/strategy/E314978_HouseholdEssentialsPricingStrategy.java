package com.freshmart.strategy;

import com.freshmart.model.E314978_Category;

public class E314978_HouseholdEssentialsPricingStrategy implements E314978_PricingStrategy {

    @Override
    public E314978_Category getCategory() {
        return E314978_Category.HOUSEHOLD_ESSENTIALS;
    }

    @Override
    public double getDeliveryFee() {
        return 500;
    }

    @Override
    public double getMinimumOrderValue() {
        return 4000;
    }

    @Override
    public double getDiscountRate() {
        return 0.10;
    }

    @Override
    public double getTaxRate() {
        return 0.10;
    }
}
