public class RegularProduct extends Product {
    // يعني منتج بيتباع بالسعر الطبيعي بتاعه، من غير خصومات أو رسوم إضافية.

    public RegularProduct(String id, String name, double basePrice) {
        super(id, name, basePrice);
    }
    @Override
    public double calculateItemTotal (int quantity) {
        if (quantity < 1) {
            throw new IllegalArgumentException("Invalid quantity");
        }
        return  basePrice* quantity;
    }
    @Override
    public String getPricingNote(){
        return "Standard price" ;
    }
}
