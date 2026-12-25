
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Store {

    private List<Product> catalog;
    private List<Order> orders;
    private int nextOrderNumber;

    // Constructor
    public Store() {

        catalog = new ArrayList<>();
        orders = new ArrayList<>();
        nextOrderNumber = 1001;

        // Add the six products from Section 2.1 here.
        // Use RegularProduct, BulkProduct, or FragileProduct.
    }

    // Get all products
    public List<Product> getCatalog() {

        return Collections.unmodifiableList(
            new ArrayList<>(catalog)
        );
    }

    // Find product by ID
    public Product findProduct(String productId) {

        if (productId != null) {

            productId = productId.trim();

            for (Product product : catalog) {

                if (product.getId().equalsIgnoreCase(productId)) {
                    return product;
                }
            }
        }

        throw new IllegalArgumentException(
            "Product not found: " + productId
        );
    }

    // Create new order
    public Order createOrder(String customerName) {

        String orderId = "ORD-" + nextOrderNumber;

        Order order = new Order(orderId, customerName);

        orders.add(order);

        nextOrderNumber++;

        return order;
    }

    // Find order by ID
    public Order findOrder(String orderId) {

        if (orderId != null) {

            orderId = orderId.trim();

            for (Order order : orders) {

                if (order.getOrderId().equalsIgnoreCase(orderId)) {
                    return order;
                }
            }
        }

        throw new IllegalArgumentException(
            "Order not found: " + orderId
        );
    }

    // Get all orders
    public List<Order> getAllOrders() {

        return Collections.unmodifiableList(
            new ArrayList<>(orders)
        );
    }
}

