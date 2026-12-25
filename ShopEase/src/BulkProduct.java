public class BulkProduct extends Product{
    // بيدي خصم لما العميل يشتري كمية كبيرة من المنتج.
    protected  int bulkThreshold ;
    protected  double discountPercent;

    public BulkProduct(int bulkThreshold, double discountPercent, String id, String name, double basePrice) {
        super(id, name, basePrice);
        if (bulkThreshold < 2) {
            throw new IllegalArgumentException("Invalid bulk threshold");
        }
        if (discountPercent <= 0 || discountPercent > 50) {
            throw new IllegalArgumentException("Invalid discount percentage");
        }


        this.bulkThreshold = bulkThreshold;
        this.discountPercent = discountPercent;
    }

    @Override
    public double calculateItemTotal(int quantity) {
        if (quantity < 1) {
        throw new IllegalArgumentException("Invalid quantity");
        }
        double total = getBasePrice() * quantity;
        if (quantity >=bulkThreshold){
            total = total - (total * discountPercent / 100);

        }
        return total;
        
    }

    @Override
    public String getPricingNote() {
        
        return discountPercent + "% off when buying"
        + bulkThreshold+ " or more";
    }
    

}
