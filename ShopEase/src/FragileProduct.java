public class FragileProduct extends Product{
    // خاص بالمنتجات القابلة للكسر يعني كل قطعة من المنتج عليها تكلفة تغليف إضافية
    protected double  packagingFee;

    public FragileProduct(String id, String name, double basePrice,double packagingFee) {
        super(id, name, basePrice);
        if (packagingFee < 0) {
            throw new IllegalArgumentException("Invalid packaging fee");
        }
        this.packagingFee = packagingFee;
    }

    @Override
    public double calculateItemTotal(int quantity) {
    
        return(basePrice + packagingFee)* quantity  ;
    }

    @Override
    public String getPricingNote() {
        
        return String.format("+ %.2f packaging fee per unit", packagingFee);
    }
    
    

}
