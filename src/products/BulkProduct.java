package products;

public class BulkProduct extends Product {
    private final int bulkThreshold;
    private final double discountPercent;

    public BulkProduct(String id, String name, double basePrice, int bulkThreshold, double discountPercent) {
        super(id, name, basePrice);
        if (bulkThreshold < 2) {
            throw new IllegalArgumentException("bulk Threshold must be at least 2");
        }
        if (discountPercent <= 0 || discountPercent > 50) {
            throw new IllegalArgumentException("Discount Percent must be between 0 and 50");

        }
        this.bulkThreshold = bulkThreshold;
        this.discountPercent = discountPercent;
    }

    public int getBulkThreshold() {
        return bulkThreshold;
    }

    public double getDiscountPercent() {
        return discountPercent;
    }

    @Override
    public double calculateItemTotal(int quantity) {
        double totalWithoutDiscountPercent = getBasePrice() * quantity;
        double totalWithDiscountPercent = totalWithoutDiscountPercent - ((totalWithoutDiscountPercent) * (discountPercent / 100));
        validateQuantity(quantity);
        if (bulkThreshold <= quantity) {
            return totalWithDiscountPercent;
        } return totalWithoutDiscountPercent;


    }

    @Override
    public String getPricingNote() {
        return discountPercent + "% off when buy " + bulkThreshold + " or more";
    }

}
