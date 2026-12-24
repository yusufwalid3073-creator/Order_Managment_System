package products;

public abstract class Product {
    private final String id;
    private String name;
    private final double basePrice;

    public Product(String id, String name, double basePrice) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Product Id must not be empty");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Product Id must not be empty");
        }
        if (basePrice <= 0) {
            throw new IllegalArgumentException("Product base price must be positive ");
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

    protected static boolean isValidQuantity(int quantity) {

        return quantity>0;

    }
    protected static void validateQuantity(int quantity){
        if (!isValidQuantity(quantity)){
            throw new IllegalArgumentException("the quantity must be positive");
        }
    }

    public abstract double calculateItemTotal(int quantity);

    public abstract String getPricingNote();
}
