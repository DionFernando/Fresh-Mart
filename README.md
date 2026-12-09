# FreshMart Grocery Delivery System

Console application in Java (JDK 11 or newer).

## Run
From the project folder:

    javac -d out $(find src -name "*.java")
    java -cp out com.freshmart.E314978_Main

Windows PowerShell:

    javac -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
    java -cp out com.freshmart.E314978_Main

Or open the folder in IntelliJ IDEA, mark `src` as the sources root and run `E314978_Main`.

## Demo logins
- Administrator password: `admin123`
- Sample customer NIC: `200012345678`

## Packages and patterns
| Package | Contents |
|---|---|
| model | Product, Customer, Order, OrderItem, enums, exception |
| builder | OrderBuilder (Builder) |
| observer | OrderObserver, OrderSubject (Observer) |
| strategy | PricingStrategy + one class per category, registry (Strategy) |
| state | OrderState + Placed / OutForDelivery / Delivered / Cancelled (State) |
| decorator | BillComponent, ProductTotalBill, Discount / DeliveryFee / Tax decorators (Decorator) |
| service | Product, customer, order, billing and invoice services |
| ui | Console menus |

## Assumptions
1. Stock status follows quantity: 0 = Out of Stock, 1-10 = Low Stock, 11+ = In Stock (admin can override).
2. Only products with status In Stock can be ordered (Low Stock is blocked).
3. Order statuses: Placed -> Out for Delivery -> Delivered, or Placed -> Cancelled.
4. Time slots: Morning 08:00-12:00, Afternoon 12:00-16:00, Evening 16:00-20:00.
5. Minimum order value: the product total must reach the minimum of the category; in a mixed order the highest minimum applies.
6. Discount applies when the product total is over LKR 10,000, using each item's category rate.
7. One delivery per order: the highest delivery fee among the order's categories is charged once.
8. Tax is charged on each category's discounted value at its rate, plus tax on the delivery fee at that category's rate.
9. Customers log in with their NIC; a single administrator logs in with a password.
10. Cancelling an order returns its items to stock.
11. Data is kept in memory while the program runs.
