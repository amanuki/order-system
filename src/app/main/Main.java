package app.main;

import app.core.Order;
import app.services.StandardOrder;
import app.services.ExpressOrder;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args) {
        ArrayList<Order> orderRegistry = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            try {
                System.out.println("\n1. Create Standard Order");
                System.out.println("2. Create Express Order");
                System.out.println("3. View All Orders");
                System.out.println("4. Exit");
                System.out.print("Choice: ");
                
                int choice = scanner.nextInt();
                scanner.nextLine(); 

                if (choice == 4) {
                    running = false;
                    break;
                }

                if (choice == 1 || choice == 2) {
                    System.out.print("Order ID: ");
                    String id = scanner.nextLine();

                    System.out.print("Base Price: ");
                    double price = scanner.nextDouble();

                    if (choice == 1) {
                        System.out.print("Shipping Fee: ");
                        double shipping = scanner.nextDouble();
                        orderRegistry.add(new StandardOrder(id, price, shipping));
                    } else {
                        System.out.print("Express Fee: ");
                        double express = scanner.nextDouble();
                        orderRegistry.add(new ExpressOrder(id, price, express));
                    }

                } else if (choice == 3) {
                    if (orderRegistry.isEmpty()) {
                        System.out.println("No orders found.");
                    } else {
                        for (Order order : orderRegistry) {
                            order.displayOrderDetails();
                            System.out.println(); 
                        }
                    }
                } else {
                    System.out.println("Invalid selection.");
                }

            } catch (InputMismatchException e) {
                System.out.println("Error: Invalid input format.");
                scanner.nextLine(); 
            } catch (Exception e) {
                System.out.println("An error occurred: " + e.getMessage());
            }
        }
        scanner.close();
    }
}
