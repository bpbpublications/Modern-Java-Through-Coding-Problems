package com.learning.java.chapter2;

import java.util.Scanner;

public class RunEComSystem {
    public static void main(String[] args) {
    	Scanner sc = new Scanner(System.in);
        Cart cart = new Cart();
        cart.addProduct(new Product("ABC Mobile", 45000));
        cart.addProduct(new Product("MNC Keyboard", 1500));

        double total = cart.getTotalAmount();
        System.out.println("Total cart value: ₹" + total);

        System.out.println("\nSelect Payment Method:");
        System.out.println("1. Credit Card");
        System.out.println("2. UPI");

        int choice = sc.nextInt();
        sc.nextLine(); // Consume newline

        Payment paymentMethod = null;

        switch (choice) {
            case 1:
                System.out.print("Enter Credit Card Number: ");
                String cardNumber = sc.nextLine();
                paymentMethod = new CreditCardPayment(cardNumber);
                break;
            case 2:
                System.out.print("Enter UPI ID: ");
                String upiId = sc.nextLine();
                paymentMethod = new UPIPayment(upiId);
                break;
            default:
                System.out.println("Invalid choice. Exiting.");
                System.exit(0);
        }

        Checkout checkout = new Checkout(paymentMethod);
        checkout.processPayment(total);

        sc.close();
    }
}
