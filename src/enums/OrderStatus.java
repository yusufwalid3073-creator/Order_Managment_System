package enums;

public enum OrderStatus {
    PENDING("Pending, waiting to be Paid."),
    PAID("Paid, waiting to be shipped."),
    SHIPPED("Shipped, waiting to be Delivered"),
    DELIVERED("Delivered Successfully"),
    CANCELLED("Canceled");
    private final String label;

    OrderStatus(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    public boolean canMoveTo(OrderStatus next) {
        return switch (this) {
            case PENDING -> next == PAID || next == CANCELLED;
            case PAID -> next == SHIPPED || next == CANCELLED;
            case SHIPPED -> next == DELIVERED;
            case CANCELLED, DELIVERED -> false;
        };
    }
}
