public interface PaymentMethod {
    public abstract String getName();
    public abstract double calculateFee(double orderTotal);
    public abstract boolean pay(double amount);
    
}
