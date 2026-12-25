
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        Store store = new Store();

        int choice = -1;

        do {
            try {
                showMenu();

                System.out.print("Choose an option: ");
                choice = readInt();

                switch (choice) {

                    case 1:
                        viewProducts(store);
                        break;

                    case 2:
                        createNewOrder(store);
                        break;

                    case 3:
                        addProductToOrder(store);
                        break;

                    case 4:
                        removeProductFromOrder(store);
                        break;

                    case 5:
                        viewOrderDetails(store);
                        break;

                    case 6:
                        payForOrder(store);
                        break;

                    case 7:
                        shipOrder(store);
                        break;

                    case 8:
                        deliverOrder(store);
                        break;

                    case 9:
                        cancelOrder(store);
                        break;

                    case 10:
                        viewAllOrders(store);
                        break;

                    case 0:
                        System.out.println("Goodbye!");
                        break;

                    default:
                        System.out.println(
                            "Error: Invalid option. Please choose a number from the menu."
                        );
                }

            } catch (NumberFormatException e) {

                System.out.println("Error: Please enter a valid number.");

            } catch (IllegalArgumentException | IllegalStateException e) {

                System.out.println("Error: " + e.getMessage());
            }

            System.out.println();

        } while (choice != 0);
    }


    // -------------------- MENU --------------------

    public static void showMenu() {

        System.out.println("========== ORDER MANAGEMENT SYSTEM ==========");
        System.out.println("1. View products");
        System.out.println("2. Create new order");
        System.out.println("3. Add product to order");
        System.out.println("4. Remove product from order");
        System.out.println("5. View order details");
        System.out.println("6. Pay for order");
        System.out.println("7. Ship order");
        System.out.println("8. Mark order delivered");
        System.out.println("9. Cancel order");
        System.out.println("10. View all orders");
        System.out.println("0. Exit");
        System.out.println("==============================================");
    }


    // -------------------- INPUT METHODS --------------------

    public static int readInt() {

        String input = scanner.nextLine();

        return Integer.parseInt(input.trim());
    }


    public static double readDouble() {

        String input = scanner.nextLine();

        return Double.parseDouble(input.trim());
    }


    public static String money(double amount) {

        return String.format(Locale.US, "%.2f", amount);
    }


    // -------------------- OPTION 1 --------------------

    public static void viewProducts(Store store) {

        List<Product> products = store.getCatalog();

        System.out.println("\n========== PRODUCT CATALOG ==========");

        if (products.isEmpty()) {
            System.out.println("No products available.");
            return;
        }

        for (Product product : products) {

            System.out.println("Product ID: " + product.getId());
            System.out.println("Name: " + product.getName());
            System.out.println("Base Price: " + money(product.getBasePrice()));
            System.out.println("Pricing Note: " + product.getPricingNote());

            System.out.println("-------------------------------------");
        }
    }


    // -------------------- OPTION 2 --------------------

    public static void createNewOrder(Store store) {

        System.out.print("Enter customer name: ");
        String customerName = scanner.nextLine();

        Order order = store.createOrder(customerName);

        System.out.println(
            "Order " + order.getOrderId()
            + " created for " + order.getCustomerName()
            + ". Status: " + order.getStatus()
        );
    }


    // -------------------- OPTION 3 --------------------

    public static void addProductToOrder(Store store) {

        System.out.print("Enter Order ID: ");
        String orderId = scanner.nextLine();

        // Find order immediately
        Order order = store.findOrder(orderId);

        System.out.print("Enter Product ID: ");
        String productId = scanner.nextLine();

        // Find product immediately
        Product product = store.findProduct(productId);

        System.out.print("Enter quantity: ");
        int quantity = readInt();

        OrderItem item = order.addItem(product, quantity);

        System.out.println("\nProduct added successfully.");
        System.out.println("Product: " + product.getName());
        System.out.println("Quantity added: " + quantity);
        System.out.println("Order ID: " + order.getOrderId());
        System.out.println("New line quantity: " + item.getQuantity());
        System.out.println("Line total: " + money(item.getTotal()));
        System.out.println("New order total: " + money(order.calculateTotal()));
    }


    // -------------------- OPTION 4 --------------------

    public static void removeProductFromOrder(Store store) {

        System.out.print("Enter Order ID: ");
        String orderId = scanner.nextLine();

        // Find order immediately
        Order order = store.findOrder(orderId);

        System.out.print("Enter Product ID: ");
        String productId = scanner.nextLine();

        order.removeItem(productId);

        System.out.println("Product removed successfully.");
        System.out.println("New order total: " + money(order.calculateTotal()));
    }


    // -------------------- OPTION 5 --------------------

    public static void viewOrderDetails(Store store) {

        System.out.print("Enter Order ID: ");
        String orderId = scanner.nextLine();

        // Find order immediately
        Order order = store.findOrder(orderId);

        System.out.println("\n========== ORDER DETAILS ==========");

        System.out.println("Order ID: " + order.getOrderId());
        System.out.println("Customer: " + order.getCustomerName());
        System.out.println("Status: " + order.getStatus());

        List<OrderItem> items = order.getItems();

        System.out.println("\nItems:");

        if (items.isEmpty()) {

            System.out.println("(no items yet)");

        } else {

            for (OrderItem item : items) {

                System.out.println(
                    "Product: " + item.getProduct().getName()
                    + " | Quantity: " + item.getQuantity()
                    + " | Line Total: " + money(item.getTotal())
                );
            }
        }

        System.out.println("\nOrder Total: " + money(order.calculateTotal()));

        if (!order.getPaymentMethodName().isEmpty()) {

            System.out.println("Payment Method: " + order.getPaymentMethodName());
            System.out.println("Payment Fee: " + money(order.getPaymentFee()));
            System.out.println("Amount Charged: " + money(order.getAmountPaid()));
        }
    }


    // -------------------- OPTION 6 --------------------

    public static void payForOrder(Store store) {

        System.out.print("Enter Order ID: ");
        String orderId = scanner.nextLine();

        // Find order immediately
        Order order = store.findOrder(orderId);

        System.out.println("\nChoose payment method:");
        System.out.println("1. Cash on Delivery");
        System.out.println("2. Card");
        System.out.println("3. Wallet");

        System.out.print("Enter your choice: ");
        int paymentChoice = readInt();

        PaymentMethod paymentMethod;

        switch (paymentChoice) {

            case 1:

                paymentMethod = new CashOnDelivery();
                break;

            case 2:

                System.out.print("Enter card holder name: ");
                String holderName = scanner.nextLine();

                System.out.print("Enter card number: ");
                String cardNumber = scanner.nextLine();

                System.out.print("Enter available limit: ");
                double availableLimit = readDouble();

                paymentMethod = new CardPayment(
                    holderName,
                    cardNumber,
                    availableLimit
                );

                break;

            case 3:

                System.out.print("Enter wallet phone number: ");
                String phoneNumber = scanner.nextLine();

                System.out.print("Enter wallet balance: ");
                double balance = readDouble();

                paymentMethod = new WalletPayment(
                    phoneNumber,
                    balance
                );

                break;

            default:

                throw new IllegalArgumentException(
                    "Invalid payment method. Please choose 1, 2, or 3."
                );
        }

        double total = order.calculateTotal();
        double fee = paymentMethod.calculateFee(total);
        double amountCharged = total + fee;

        boolean paymentSuccessful = order.pay(paymentMethod);

        if (paymentSuccessful) {

            System.out.println("\nPayment successful!");
            System.out.println("Order ID: " + order.getOrderId());
            System.out.println("Payment Method: " + order.getPaymentMethodName());
            System.out.println("Order Total: " + money(total));
            System.out.println("Payment Fee: " + money(order.getPaymentFee()));
            System.out.println("Amount Charged: " + money(order.getAmountPaid()));
            System.out.println("Status: " + order.getStatus());

        } else {

            System.out.println(
                "Payment declined by " + paymentMethod.getName()
                + ". Order " + order.getOrderId()
                + " is still PENDING."
            );
        }
    }


    // -------------------- OPTION 7 --------------------

    public static void shipOrder(Store store) {

        System.out.print("Enter Order ID: ");
        String orderId = scanner.nextLine();

        // Find order immediately
        Order order = store.findOrder(orderId);

        order.ship();

        System.out.println("Order shipped successfully.");
        System.out.println("New Status: " + order.getStatus());
    }


    // -------------------- OPTION 8 --------------------

    public static void deliverOrder(Store store) {

        System.out.print("Enter Order ID: ");
        String orderId = scanner.nextLine();

        // Find order immediately
        Order order = store.findOrder(orderId);

        order.deliver();

        System.out.println("Order delivered successfully.");
        System.out.println("New Status: " + order.getStatus());
    }


    // -------------------- OPTION 9 --------------------

    public static void cancelOrder(Store store) {

        System.out.print("Enter Order ID: ");
        String orderId = scanner.nextLine();

        // Find order immediately
        Order order = store.findOrder(orderId);

        double refund = order.cancel();

        System.out.println("Order " + order.getOrderId() + " cancelled.");

        if (refund > 0) {

            System.out.println("Refund Amount: " + money(refund));
            System.out.println("Payment fee is not refunded.");

        } else {

            System.out.println("No refund is needed.");
        }
    }


    // -------------------- OPTION 10 --------------------

    public static void viewAllOrders(Store store) {

        List<Order> orders = store.getAllOrders();

        System.out.println("\n========== ALL ORDERS ==========");

        if (orders.isEmpty()) {

            System.out.println("No orders yet.");
            return;
        }

        for (Order order : orders) {

            System.out.println(
                "Order ID: " + order.getOrderId()
                + " | Customer: " + order.getCustomerName()
                + " | Number of lines: " + order.getItems().size()
                + " | Total: " + money(order.calculateTotal())
                + " | Status: " + order.getStatus()
            );
        }
    }
}
