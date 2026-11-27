package com.example.canteen;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.SpringApplication;

@SpringBootApplication
public class CanteenBillApplication {

    public static void main(String[] args) {
        SpringApplication.run(CanteenBillApplication.class, args);

        // Intentional code-quality issues for the lab experiment:
        int a = 2;          // Weak variable name: burger quantity
        int b = 3;          // Weak variable name: juice quantity
        int c = 1;          // Weak variable name: pizza quantity
        int unused = 500;   // Intentionally unused variable

        double x = 50.0;    // Weak variable name: burger price
        double y = 30.0;    // Weak variable name: juice price
        double z = 120.0;   // Weak variable name: pizza price

        double total = 0.0;

        total = total + (a * x);
        total = total + (b * y);
        total = total + (c * z);

        System.out.println("\n========== CANTEEN BILL ==========");
        System.out.println("Burger (" + a + "): Rs. " + (a * x));
        System.out.println("Juice (" + b + "): Rs. " + (b * y));
        System.out.println("Pizza (" + c + "): Rs. " + (c * z));
        System.out.println("----------------------------------");
        System.out.println("Total Amount: Rs. " + total);
        System.out.println("Thank You!");
        System.out.println("Thank You!"); // Intentionally repeated statement
        System.out.println("==================================");
    }
}
