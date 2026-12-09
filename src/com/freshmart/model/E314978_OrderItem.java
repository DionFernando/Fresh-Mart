package com.freshmart.model;

public class E314978_OrderItem {
    private final E314978_Product product;
    private int quantity;
    private final double unitPriceAtOrder; 

    public E314978_OrderItem(E314978_Product product, int quantity) {
        if (quantity <= 0) {
            throw new E314978_FreshMartException("Quantity must be at least 1.");
        }
        this.product = product;
        this.quantity = quantity;
        this.unitPriceAtOrder = product.getUnitPrice();
    }

    public double getLineTotal() {
        return unitPriceAtOrder * quantity;
    }

    public void increaseQuantity(int extra) {
        this.quantity += extra;
    }

    public E314978_Product getProduct() { return product; }
    public E314978_Category getCategory() { return product.getCategory(); }
    public int getQuantity() { return quantity; }
    public double getUnitPriceAtOrder() { return unitPriceAtOrder; }
}
