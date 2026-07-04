package com.operators;

class ShoppingCart {

    private double price;
    private int quantity;
    private int itemCount = 0;

    // Constructor
    ShoppingCart(double price, int quantity) {
        this.price = price;
        this.quantity = quantity;

        // unary operator to maintain item count
        itemCount += quantity;   // can also be written as itemCount++
    }

    // Method to calculate total amount
    double calculateTotal() {
        return price * quantity;   // arithmetic operator
    }

    // Method to calculate discount using only arithmetic operators
    double calculateDiscount() {
        double total = calculateTotal();

        // For every 1500 → 300 discount
        // integer division automatically handles grouping
        return (int)(total / 1500) * 300;
    }

    // Final payable amount (no condition used)
    double finalAmount() {
        return calculateTotal() - calculateDiscount();
    }

    // Display details
    void display() {
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Items in Cart: " + itemCount);
        System.out.println("Total Amount: " + calculateTotal());
        System.out.println("Discount: " + calculateDiscount());
        System.out.println("Final Payable: " + finalAmount());
    }

    // Main method to test
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart(500, 4); // total = 2000
        cart.display();
    }
}