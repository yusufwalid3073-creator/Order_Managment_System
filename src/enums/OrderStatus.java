package enums;

public enum OrderStatus {
    PENDING("Pending, waiting to be Paid."),
    PAID("Paid, waiting to be shipped."),
    SHIPPED("Shipped, waiting to be Delivered"),
    DELIVERED("Delivered Successfully"),
    CANCELED("Canceled");
    private final String label;

    OrderStatus(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    public boolean canToMove(OrderStatus next) {
        return switch (this) {
            case PENDING -> next == PAID || next == CANCELED;
            case PAID -> next == SHIPPED || next == CANCELED;
            case SHIPPED -> next == DELIVERED;
            case CANCELED, DELIVERED -> false;
        };
    }
}
