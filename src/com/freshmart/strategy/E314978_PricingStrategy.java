package com.freshmart.strategy;

import com.freshmart.model.E314978_Category;

public interface E314978_PricingStrategy {
    E314978_Category getCategory();
    double getDeliveryFee();
    double getMinimumOrderValue();
    double getDiscountRate();  
    double getTaxRate();       

    default double calculateDiscount(double amount) {
        return amount * getDiscountRate();
    }

    default double calculateTax(double amount) {
        return amount * getTaxRate();
    }
}
