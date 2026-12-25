import java.util.ArrayList;
import java.util.List;

public class Order {
    // الـ Order هو مركز النظام، يعني هو المسؤول عن إدارة
    //  الطلب من أول ما العميل يضيف المنتجات
    //  لحد ما الطلب يتسلم أو يتلغي.
    private String orderId;
    private String customerName ;
    private List<OrderItem> items;
    private OrderStatus status;
    private String paymentMethodName;
    private double paymentFee;
    private double  amountPaid;
    public Order(String orderId, String customerName) {

    if (customerName == null || customerName.trim().isEmpty()) {
        throw new IllegalArgumentException("Customer name cannot be empty");
    }

    this.orderId = orderId;
    this.customerName = customerName.trim();
    this.items = new ArrayList<>();
    this.status = OrderStatus.PENDING;
    this.paymentMethodName = "";
    this.paymentFee = 0.0;
    this.amountPaid = 0.0;

}

    public String getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public String getPaymentMethodName() {
        return paymentMethodName;
    }

    public double getPaymentFee() {
        return paymentFee;
    }

    public double getAmountPaid() {
        return amountPaid;
    }
    public boolean statusRule(OrderStatus next){
        return status.canMoveTo(next);
    }
    public void changeStatus(OrderStatus next) {
    if (!status.canMoveTo(next)) {
        throw new IllegalStateException("Cannot move from " + status + " to " + next);
    }
    status = next;
}
    public OrderItem addItem(Product product, int quantity) {

    // Check order status
        if (status != OrderStatus.PENDING) {
            throw new IllegalStateException("Order cannot be modified");
        }

    // Validate product and quantity
        if (product == null || quantity < 1 || quantity > 50) {
            throw new IllegalArgumentException("Invalid product or quantity");
        }

    // Search for existing product
        for (OrderItem item : items) {

            if (item.getProduct().getId().equalsIgnoreCase(product.getId())) {

                item.increaseQuantity(quantity);

                return item;
        }
    }

    // Product does not exist
        OrderItem newItem = new OrderItem(product, quantity);

        items.add(newItem);

        return newItem;
}
    public void removeItem(String productId) {

    if (status != OrderStatus.PENDING) {
        throw new IllegalStateException("Order cannot be modified");
    }

    if (productId == null || productId.isBlank()) {
        throw new IllegalArgumentException("Invalid product ID");
    }

    for (OrderItem item : items) {

        if (item.getProduct().getId().equalsIgnoreCase(productId)) {
            items.remove(item);
            return;
        }
    }

    throw new IllegalArgumentException("Product not found");
    }

    public double calculateTotal() {

        double total = 0;

        for (OrderItem item : items) {
            total += item.getTotal();
        }

        return total;
        }

        // pay
    public boolean pay(PaymentMethod method) {

        if (method == null) {
            throw new IllegalArgumentException("Payment method cannot be null");
        }

        if (status != OrderStatus.PENDING) {
            throw new IllegalStateException("Order cannot be paid");
        }

        if (items.isEmpty()) {
            throw new IllegalStateException("Cannot pay for an empty order");
        }

        double total = calculateTotal();

        double fee = method.calculateFee(total);

        double amount = total + fee;

        if (!method.pay(amount)) {
            return false;
        }

        paymentMethodName = method.getName();
        paymentFee = fee;
        amountPaid = amount;
        status = OrderStatus.PAID;

        return true;
    }
    // ship
    public void ship() {

        if (status != OrderStatus.PAID) {
            throw new IllegalStateException("Order must be paid first");
        }

        status = OrderStatus.SHIPPED;
    }
    // deliver
    public void deliver() {

        if (status != OrderStatus.SHIPPED) {
            throw new IllegalStateException("Order must be shipped first");
        }

        status = OrderStatus.DELIVERED;
    }
    // cancel
    public double cancel() {

        if (status == OrderStatus.PENDING) {
            status = OrderStatus.CANCELLED;
            return 0;
        }

        if (status == OrderStatus.PAID) {
            double refund = calculateTotal();

            status = OrderStatus.CANCELLED;

            return refund;
        }

        throw new IllegalStateException("Order cannot be cancelled");
    }
    


}