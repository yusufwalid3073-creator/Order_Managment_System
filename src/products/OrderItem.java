package products;

public class OrderItem {
    private Product product;
    private int quantity;

    public OrderItem(Product product, int quantity) {

        if (product == null) {
            throw new IllegalArgumentException("Product must not be Null");
        }
        if (quantity < 1 || quantity > 50) {
            throw new IllegalArgumentException("the quatity must be between 1 and 50");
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

    public double getTotal() {
        return product.calculateItemTotal(quantity);
    }

    public void increaseQuantity(int extra) {
        if (extra <= 0) {
            throw new IllegalArgumentException("the extra quantity");
        }
        if ((quantity+extra)<=0||(quantity+extra)>50){
            throw new IllegalArgumentException("the quantity must be between 1 and 50");
        }
        quantity+=extra;
    }
}
