package org.example;


import org.example.order.Order;
import org.example.order.OrderItem;
import org.example.payment.CardPayment;
import org.example.payment.CashOnDelivery;
import org.example.payment.PaymentMethod;
import org.example.payment.WalletPayment;
import org.example.product.Product;
import org.example.store.Store;

import java.util.Scanner;

public class Main {
  private static final Store store = new Store();
  private static final Scanner scanner = new Scanner(System.in);

         public static void main(String[] args) {

             Main app = new Main();

             int choice;

             do {
                 app.showMenu();

                 try {
                     choice = Integer.parseInt(scanner.nextLine());

                     switch (choice) {

                         case 1 -> app.viewProducts();

                         case 2 -> app.createNewOrder(scanner);

                         case 3 -> app.addProductToOrder(scanner);

                         case 4 -> app.removeProductFromOrder(scanner);

                         case 5 -> app.viewOrderDetails(scanner);

                         case 6 -> app.payForOrder(scanner);

                         case 7 -> app.shipOrder(scanner);

                         case 8 -> app.deliverOrder(scanner);

                         case 9 -> app.cancelOrder(scanner);

                         case 10 -> app.viewAllOrders();

                         case 0 -> System.out.println("Goodbye!");

                         default -> System.out.println(
                                 "Error: Invalid option. Please choose a number from the menu."
                         );
                     }

                 } catch (IllegalArgumentException e) {
                     choice = -1;
                     System.out.println("Error: Please enter a valid number.");
                 }

             } while (choice != 0);
         }


    public void showMenu(){
        System.out.println( "===== ShopEase Order Manager =====\n"+
        "1. View products\n" +
        "2. Create new order\n"+
        "3. Add product to order\n"+
        "4. Remove product from order\n"+
        "5. View order details\n"+
        "6. Pay for order\n"+
        "7. Ship order\n"+
        "8. Mark order as delivered\n"+
        "9. Cancel order\n"+
        "10. View all orders\n"+
        "0. Exit\n"+
        "Choose an option: " );
    }

    public void viewProducts(){
        for (Product product:store.getCatalog()){
            System.out.println( "ID: " + product.getId());
            System.out.println("Name: " + product.getName());
            System.out.printf("price: "+ "%.2f%n",product.getBasePrice());
            System.out.println("pricing: "+product.getPricingNote());
        }
    }

    public void createNewOrder(Scanner scanner){
        System.out.println("Customer name: ");
        String customerName = scanner.nextLine();
        try {
            Order order = store.createOrder(customerName);
            System.out.println("Order: " + order.getOrderId());
            System.out.println("Created for: " + customerName);
            System.out.println("Status: " + order.getStatus());

        }catch (IllegalArgumentException | IllegalStateException e){
            System.out.println("error, no order is created.");

        }

    }

    public void addProductToOrder(Scanner scanner){
        System.out.println("Order ID: ");
         String orderId =scanner.nextLine();
        Order order;
         try {
             order = store.findOrder(orderId);
         }catch (IllegalArgumentException | IllegalStateException e){
             System.out.println("Unknown order");
             return;
         }


        System.out.println("Product ID: ");
         String productId =scanner.nextLine();
        Product product;
         try {
            product = store.findProduct(productId);
         }catch (IllegalArgumentException | IllegalStateException e){
             System.out.println("Unknown product");
             return;
         }
        System.out.println("quantity you need ");
         int quantity;
         try { quantity = Integer.parseInt(scanner.nextLine());}
         catch (IllegalArgumentException e){
             System.out.println("Error: please enter a valid quantity");
             return;
         }
         OrderItem orderItem;
         try {
             orderItem = order.addItem(product,quantity);
             System.out.println("Added " + quantity + " x " + product.getName()
                     + " to " + order.getOrderId());

             System.out.println("Now: quantity " + orderItem.getQuantity());
         }catch (IllegalArgumentException | IllegalStateException e){
             System.out.println("error: "+ e.getMessage());
             return;
         }



    }


    public void removeProductFromOrder(Scanner scanner){
        System.out.println("Enter Order ID: ");
        String orderId =scanner.nextLine();
        Order order;
        try {
            order = store.findOrder(orderId);
        }catch (IllegalArgumentException | IllegalStateException e){
            System.out.println("Unknown order");
            return;
        }


        System.out.println("Enter Product ID: ");
        String productId =scanner.nextLine();
        Product product;
        try {
            product = store.findProduct(productId);
        }catch (IllegalArgumentException | IllegalStateException e){
            System.out.println("Unknown product");
            return;
        }

        try {
            order.removeItem(productId);
            System.out.println("Removed: " + productId +
                    "from "  + orderId + "\n" +  "New total: "+String.format("%.2f",order.calculateTotal() ));
        }catch (IllegalArgumentException | IllegalStateException e){
            System.out.println("error: " + e.getMessage());
        }


    }
    public void viewOrderDetails(Scanner scanner) {
        System.out.println("Enter Order ID: ");
        String orderId = scanner.nextLine();
        Order order;
        try {
            order = store.findOrder(orderId);
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println(e.getMessage());
            return;
        }

        System.out.println("Order ID: " + order.getOrderId());
        System.out.println("Customer: " + order.getCustomerName());
        System.out.println("Status: " + order.getStatus().getLabel());
        System.out.println("\nItems:");

        if (order.getItems().isEmpty()) {
            System.out.println("(no items yet)");
        } else {

            for (OrderItem item : order.getItems()) {

                System.out.println(
                        item.getProduct().getName()
                                + " | Quantity: " + item.getQuantity()
                                + " | Line Total: "
                                + String.format("%.2f", item.getTotal())
                );


            }

        }
        System.out.println("Order Total: "
                + String.format("%.2f", order.calculateTotal()));

    }


    public void payForOrder(Scanner scanner) {

        System.out.println("Enter Order ID: ");
        String orderId = scanner.nextLine();

        Order order;

        try {
            order = store.findOrder(orderId);
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
            return;
        }

        System.out.println("Order Total: "
                + String.format("%.2f", order.calculateTotal()));

        System.out.println("Choose Payment Method:");
        System.out.println("1. Cash on Delivery");
        System.out.println("2. Card");
        System.out.println("3. Wallet");

        int choice;

        try {
            choice = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid number.");
            return;
        }

        PaymentMethod method;

        try {
            switch (choice) {

                case 1 -> method = new CashOnDelivery();

                case 2 -> {
                    System.out.println("Enter card holder name:");
                    String holderName = scanner.nextLine();

                    System.out.println("Enter card number:");
                    String cardNumber = scanner.nextLine();

                    System.out.println("Enter available limit:");
                    double limit = Double.parseDouble(scanner.nextLine());

                    method = new CardPayment(holderName, cardNumber, limit);
                }

                case 3 -> {
                    System.out.println("Enter phone number:");
                    String phoneNumber = scanner.nextLine();

                    System.out.println("Enter wallet balance:");
                    double balance = Double.parseDouble(scanner.nextLine());

                    method = new WalletPayment(phoneNumber, balance);
                }

                default -> throw new IllegalArgumentException(
                        "Invalid payment method choice."
                );
            }

            boolean paid = order.pay(method);

            if (paid) {
                System.out.println("Payment successful!");
                System.out.println("Payment Method: " + method.getName());
                System.out.println("Order Total: "
                        + String.format("%.2f", order.calculateTotal()));
                System.out.println("Payment Fee: "
                        + String.format("%.2f", order.getPaymentFee()));
                System.out.println("Amount Charged: "
                        + String.format("%.2f", order.getAmountPaid()));
                System.out.println("New Status: " + order.getStatus());
            } else {
                System.out.println("Payment declined by "
                        + method.getName() + ". Order "
                        + order.getOrderId() + " is still PENDING.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid number.");
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void shipOrder(Scanner scanner) {

        System.out.println("Enter Order ID: ");
        String orderId = scanner.nextLine();

        try {
            Order order = store.findOrder(orderId);

            order.ship();

            System.out.println("Order " + order.getOrderId()
                    + " is now " + order.getStatus());

        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }


    public void deliverOrder(Scanner scanner) {

        System.out.println("Enter Order ID: ");
        String orderId = scanner.nextLine();

        try {
            Order order = store.findOrder(orderId);

            order.deliver();

            System.out.println("Order " + order.getOrderId()
                    + " is now " + order.getStatus());

        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void cancelOrder(Scanner scanner) {

        System.out.println("Enter Order ID: ");
        String orderId = scanner.nextLine();

        try {
            Order order = store.findOrder(orderId);

            double refund = order.cancel();

            if (refund > 0) {
                double notRefundedFee = order.getPaymentFee();

                System.out.println("Order " + order.getOrderId() + " cancelled.");
                System.out.println("Refund: " + String.format("%.2f", refund));
                System.out.println("Non-refundable fee: "
                        + String.format("%.2f", notRefundedFee));

            } else {
                System.out.println("Order " + order.getOrderId()
                        + " cancelled. No refund is needed.");
            }

        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void viewAllOrders() {

        if (store.getAllOrders().isEmpty()) {
            System.out.println("No orders yet.");
            return;
        }

        for (Order order : store.getAllOrders()) {

            System.out.println(
                    "Order ID: " + order.getOrderId()
                            + " | Customer: " + order.getCustomerName()
                            + " | Number of lines: " + order.getItems().size()
                            + " | Total: " + String.format("%.2f", order.calculateTotal())
                            + " | Status: " + order.getStatus()
            );
        }
    }


  }