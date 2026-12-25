public class OrderItem {
    private Product product;
    private int quantity ;

    public OrderItem(Product product, int quantity) {
        if  (product== null ) {
            throw new IllegalArgumentException("Invalid product ");
        }
        
        if (  quantity< 1 || quantity >50) {
            throw new IllegalArgumentException("Invalid quantity");
        }
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }
    public double getTotal(){
        return product.calculateItemTotal(quantity);
    }
    // تزود كمية المنتج الموجود بالفعل في الطلب
    //  بدل ما نعمل OrderItem جديد لنفس المنتج.
    public void increaseQuantity(int extra) {
        if ( extra < 1 || extra+quantity >50) {
            throw new IllegalArgumentException("Invalid quantity");
        }
        quantity=quantity+extra;
    }
    

    
}

