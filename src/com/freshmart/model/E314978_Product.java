package com.freshmart.model;

public class E314978_Product {
    public static final int LOW_STOCK_THRESHOLD = 10;

    private final String productId;
    private String name;
    private E314978_Category category;
    private double unitPrice;
    private int stockQuantity;
    private E314978_StockStatus stockStatus;

    public E314978_Product(String productId, String name, E314978_Category category,
                            double unitPrice, int stockQuantity) {
        this.productId = productId;
        setName(name);
        this.category = category;
        setUnitPrice(unitPrice);
        updateStockQuantity(stockQuantity);
    }

    public void updateStockQuantity(int quantity) {
        if (quantity < 0) {
            throw new E314978_FreshMartException("Stock quantity cannot be negative.");
        }
        this.stockQuantity = quantity;
        if (quantity == 0) {
            stockStatus = E314978_StockStatus.OUT_OF_STOCK;
        } else if (quantity <= LOW_STOCK_THRESHOLD) {
            stockStatus = E314978_StockStatus.LOW_STOCK;
        } else {
            stockStatus = E314978_StockStatus.IN_STOCK;
        }
    }

    public void setStockStatus(E314978_StockStatus stockStatus) {
        if (stockStatus != E314978_StockStatus.OUT_OF_STOCK && stockQuantity == 0) {
            throw new E314978_FreshMartException(
                    "A product with zero quantity can only be marked Out of Stock.");
        }
        this.stockStatus = stockStatus;
    }

    public boolean isInStock() {
        return stockStatus == E314978_StockStatus.IN_STOCK;
    }

    public void reduceStock(int quantity) {
        if (quantity > stockQuantity) {
            throw new E314978_FreshMartException("Not enough stock for " + name + ".");
        }
        updateStockQuantity(stockQuantity - quantity);
    }

    public void restoreStock(int quantity) {
        updateStockQuantity(stockQuantity + quantity);
    }

    public String getProductId() { return productId; }
    public String getName() { return name; }
    public E314978_Category getCategory() { return category; }
    public double getUnitPrice() { return unitPrice; }
    public int getStockQuantity() { return stockQuantity; }
    public E314978_StockStatus getStockStatus() { return stockStatus; }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new E314978_FreshMartException("Product name cannot be empty.");
        }
        this.name = name.trim();
    }

    public void setCategory(E314978_Category category) { this.category = category; }

    public void setUnitPrice(double unitPrice) {
        if (unitPrice <= 0) {
            throw new E314978_FreshMartException("Unit price must be greater than zero.");
        }
        this.unitPrice = unitPrice;
    }

    @Override
    public String toString() {
        return String.format("%-6s %-28s %-22s %10.2f %6d   %s",
                productId, name, category, unitPrice, stockQuantity, stockStatus);
    }

    public static String tableHeader() {
        return String.format("%-6s %-28s %-22s %10s %6s   %s",
                "ID", "Name", "Category", "Price(LKR)", "Qty", "Status");
    }
}
