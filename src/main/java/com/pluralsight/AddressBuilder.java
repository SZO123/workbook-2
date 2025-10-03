package com.pluralsight;

import java.util.Scanner;

public class AddressBuilder {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        StringBuilder info = new StringBuilder();

        System.out.print("Full name: ");
        String fullName = scanner.nextLine();

        System.out.print("Billing Street: ");
        String billingStreet = scanner.nextLine();
        System.out.print("Billing city: ");
        String billingCity = scanner.nextLine();
        System.out.print("Billing State: ");
        String billingState = scanner.nextLine();
        System.out.print("Billing Zip: ");
        String billingZip = scanner.nextLine();

        System.out.print("Shipping Street: ");
        String shippingStreet = scanner.nextLine();
        System.out.print("Shipping City: ");
        String shippingCity = scanner.nextLine();
        System.out.print("Shipping State: ");
        String shippingState = scanner.nextLine();
        System.out.print("Shipping zip ");
        String shippingZip = scanner.nextLine();

        info.append(fullName).append("\n\n");

        info.append(billingStreet).append("\n");
        info.append(billingCity).append(", ");
        info.append(billingState).append(" ");
        info.append(billingZip);


        info.append(shippingStreet).append("\n");
        info.append(shippingCity).append(", ");
        info.append(shippingState).append(" ");
        info.append(shippingZip);


        System.out.println(info);
    }
}
