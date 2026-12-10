package com.freshmart.decorator;

import com.freshmart.model.E314978_Category;
import com.freshmart.model.E314978_Order;
import com.freshmart.model.E314978_OrderItem;
import com.freshmart.strategy.E314978_PricingStrategy;
import com.freshmart.strategy.E314978_PricingStrategyRegistry;

import java.util.EnumMap;
import java.util.Map;

public class E314978_BillingContext {
    public static final double DISCOUNT_THRESHOLD = 10_000;

    private final E314978_Order order;
    private final E314978_PricingStrategyRegistry registry;
    private final Map<E314978_Category, Double> subtotalsByCategory = new EnumMap<>(E314978_Category.class);

    public E314978_BillingContext(E314978_Order order, E314978_PricingStrategyRegistry registry) {
        this.order = order;
        this.registry = registry;
        for (E314978_OrderItem item : order.getItems()) {
            subtotalsByCategory.merge(item.getCategory(), item.getLineTotal(), Double::sum);
        }
    }

    public E314978_Order getOrder() {
        return order;
    }

    public Map<E314978_Category, Double> getSubtotalsByCategory() {
        return subtotalsByCategory;
    }

    public E314978_PricingStrategy strategyFor(E314978_Category category) {
        return registry.getStrategy(category);
    }

    public double getProductTotal() {
        double total = 0;
        for (double subtotal : subtotalsByCategory.values()) {
            total += subtotal;
        }
        return total;
    }

    public boolean isDiscountEligible() {
        return getProductTotal() > DISCOUNT_THRESHOLD;
    }

    public double getDiscountFor(E314978_Category category) {
        if (!isDiscountEligible()) {
            return 0;
        }
        return strategyFor(category).calculateDiscount(subtotalsByCategory.get(category));
    }

    public E314978_PricingStrategy getDeliveryStrategy() {
        E314978_PricingStrategy chosen = null;
        for (E314978_Category category : subtotalsByCategory.keySet()) {
            E314978_PricingStrategy strategy = strategyFor(category);
            if (chosen == null || strategy.getDeliveryFee() > chosen.getDeliveryFee()) {
                chosen = strategy;
            }
        }
        return chosen;
    }
}
