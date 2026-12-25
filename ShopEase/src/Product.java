public abstract class Product {
    protected  String id;
    protected  String name;
    protected  double  basePrice;

    public Product( String id, String name,double basePrice){
        if (id ==null|| id.isBlank()) {
        throw new IllegalArgumentException("Invalid product ID");
            }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Invalid product name");
        }
        if (basePrice <= 0) {
            throw new IllegalArgumentException("Invalid base price");
        }

        this.id = id;
        this.name = name;
        this.basePrice = basePrice;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getBasePrice() {
        return basePrice;
    }
    public abstract double calculateItemTotal(int quantity);
    public abstract String getPricingNote();
    
}
