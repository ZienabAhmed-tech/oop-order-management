public class WalletPayment implements PaymentMethod {
    private String phoneNumber;
    private double balance ;

    public WalletPayment( String phoneNumber,double balance) {
        if(!phoneNumber.matches("01[0-9]{9}")){
            throw new IllegalArgumentException("Invalid phoneNumber ");
        }
        if ( balance < 0) {
            throw new IllegalArgumentException("Invalid balance ");
        }
        this.phoneNumber = phoneNumber;
        this.balance = balance;
    }
    @Override
    public double calculateFee(double orderTotal) {
        return 0.00;
    }

    @Override
    public String getName() {
        
        return "Wallet "+phoneNumber;
    }

    @Override
    public boolean pay(double amount) {
        if(amount<=balance){
            balance-=amount;
            return true;}
        else{
            return false;}
    }
    

}
