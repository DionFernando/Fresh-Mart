package com.freshmart.builder;

import com.freshmart.model.E314978_Customer;
import com.freshmart.model.E314978_FreshMartException;
import com.freshmart.model.E314978_Order;
import com.freshmart.model.E314978_OrderItem;
import com.freshmart.model.E314978_Product;
import com.freshmart.model.E314978_TimeSlot;
import com.freshmart.state.E314978_OrderState;
import com.freshmart.state.E314978_PlacedState;
import com.freshmart.strategy.E314978_PricingStrategy;
import com.freshmart.strategy.E314978_PricingStrategyRegistry;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class E314978_OrderBuilder {
    private final E314978_PricingStrategyRegistry pricingRegistry;
    private E314978_Customer customer;
    private final Map<String, E314978_OrderItem> items = new LinkedHashMap<>();
    private LocalDate deliveryDate;
    private E314978_TimeSlot timeSlot;
    private E314978_OrderState initialState = new E314978_PlacedState();

    public E314978_OrderBuilder(E314978_PricingStrategyRegistry pricingRegistry) {
        this.pricingRegistry = pricingRegistry;
    }

    public E314978_OrderBuilder forCustomer(E314978_Customer customer) {
        this.customer = customer;
        return this;
    }

    public E314978_OrderBuilder addItem(E314978_Product product, int quantity) {
        if (product == null) {
            throw new E314978_FreshMartException("Product not found.");
        }
        if (quantity <= 0) {
            throw new E314978_FreshMartException("Quantity must be at least 1.");
        }
        E314978_OrderItem existing = items.get(product.getProductId());
        if (existing != null) {
            existing.increaseQuantity(quantity);
        } else {
            items.put(product.getProductId(), new E314978_OrderItem(product, quantity));
        }
        return this;
    }

    public E314978_OrderBuilder removeItem(String productId) {
        items.remove(productId);
        return this;
    }

    public E314978_OrderBuilder deliveryDate(LocalDate deliveryDate) {
        this.deliveryDate = deliveryDate;
        return this;
    }

    public E314978_OrderBuilder timeSlot(E314978_TimeSlot timeSlot) {
        this.timeSlot = timeSlot;
        return this;
    }

    public E314978_OrderBuilder initialState(E314978_OrderState initialState) {
        this.initialState = initialState;
        return this;
    }

    public List<E314978_OrderItem> getItems() {
        return new ArrayList<>(items.values());
    }

    public double getCurrentProductTotal() {
        double total = 0;
        for (E314978_OrderItem item : items.values()) {
            total += item.getLineTotal();
        }
        return total;
    }

    public E314978_Order build() {
        validate();
        return new E314978_Order(customer, new ArrayList<>(items.values()),
                deliveryDate, timeSlot, initialState);
    }

    private void validate() {
        if (customer == null) {
            throw new E314978_FreshMartException("An order must belong to a registered customer.");
        }

        if (items.isEmpty()) {
            throw new E314978_FreshMartException("The order must contain at least one product.");
        }

        for (E314978_OrderItem item : items.values()) {
            E314978_Product product = item.getProduct();
            if (!product.isInStock()) {
                throw new E314978_FreshMartException("'" + product.getName() + "' is "
                        + product.getStockStatus() + ". Only In Stock products can be ordered.");
            }
            if (item.getQuantity() > product.getStockQuantity()) {
                throw new E314978_FreshMartException("Only " + product.getStockQuantity()
                        + " unit(s) of '" + product.getName() + "' are available.");
            }
        }

        if (deliveryDate == null) {
            throw new E314978_FreshMartException("Please select a delivery date.");
        }
        if (timeSlot == null) {
            throw new E314978_FreshMartException("Please select a delivery time slot.");
        }

        if (!deliveryDate.isAfter(LocalDate.now())) {
            throw new E314978_FreshMartException(
                    "Same-day or past delivery is not allowed. The earliest delivery date is "
                            + LocalDate.now().plusDays(1) + ".");
        }

        E314978_PricingStrategy strictest = null;
        for (E314978_OrderItem item : items.values()) {
            E314978_PricingStrategy strategy = pricingRegistry.getStrategy(item.getCategory());
            if (strictest == null || strategy.getMinimumOrderValue() > strictest.getMinimumOrderValue()) {
                strictest = strategy;
            }
        }
        double productTotal = getCurrentProductTotal();
        if (productTotal < strictest.getMinimumOrderValue()) {
            throw new E314978_FreshMartException(String.format(
                    "The minimum order value for %s is LKR %,.2f (your product total: LKR %,.2f).",
                    strictest.getCategory(), strictest.getMinimumOrderValue(), productTotal));
        }
    }
}
