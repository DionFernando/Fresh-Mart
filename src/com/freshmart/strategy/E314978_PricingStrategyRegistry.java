package com.freshmart.strategy;

import com.freshmart.model.E314978_Category;
import com.freshmart.model.E314978_FreshMartException;

import java.util.Collection;
import java.util.EnumMap;
import java.util.Map;

public class E314978_PricingStrategyRegistry {
    private final Map<E314978_Category, E314978_PricingStrategy> strategies =
            new EnumMap<>(E314978_Category.class);

    public E314978_PricingStrategyRegistry() {
        register(new E314978_VegetablesPricingStrategy());
        register(new E314978_FruitsPricingStrategy());
        register(new E314978_DairyPricingStrategy());
        register(new E314978_HouseholdEssentialsPricingStrategy());
    }

    public void register(E314978_PricingStrategy strategy) {
        strategies.put(strategy.getCategory(), strategy);
    }

    public E314978_PricingStrategy getStrategy(E314978_Category category) {
        E314978_PricingStrategy strategy = strategies.get(category);
        if (strategy == null) {
            throw new E314978_FreshMartException("No pricing strategy for category " + category);
        }
        return strategy;
    }

    public Collection<E314978_PricingStrategy> getAllStrategies() {
        return strategies.values();
    }
}
