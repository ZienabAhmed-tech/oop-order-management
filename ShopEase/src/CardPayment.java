public class CardPayment implements PaymentMethod{
    private String cardHolderName;
    private String cardNumber;
    private double  availableLimit;
    
    public CardPayment(String cardHolderName, String cardNumber, double availableLimit) {
        if (cardHolderName ==null||cardHolderName.isBlank()) {
        throw new IllegalArgumentException("Invalid cardHolderName");
            }
        if(!cardNumber.matches("[0-9]{16}")){
            throw new IllegalArgumentException("Invalid cardNumber ");
        }
        if ( availableLimit <= 0) {
            throw new IllegalArgumentException("Invalid availableLimit ");
        }
        this.cardHolderName = cardHolderName;
        this.cardNumber = cardNumber;
        this.availableLimit = availableLimit;
    }
    

    @Override
    public double calculateFee(double orderTotal) {
        return orderTotal *2/100;
    }

    @Override
    public String getName() {

        return "Card ending "+cardNumber.substring(12);
    }

    @Override
    public boolean pay(double amount) {
        if(amount<=availableLimit){
            availableLimit=availableLimit-amount;
            return true;}
        else{
            return false;}
    
    }
    

}
