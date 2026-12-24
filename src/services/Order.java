package services;

import enums.OrderStatus;
import payments.PaymentMethod;
import products.OrderItem;
import products.Product;

import java.util.ArrayList;
import java.util.List;


public class Order {
    private final String orderID;
    private String customerName;
    private List<OrderItem> items = new ArrayList<>();
    private OrderStatus status;
    private PaymentMethod paymentMethodName;
    private double paymentFee;
    private double amountPaid;

    public Order(String orderID, String customerName) {
        if (orderID == null || orderID.isBlank()) {
            throw new IllegalArgumentException("Order ID must not be empty");
        }
        if (customerName == null || customerName.isBlank()) {
            throw new IllegalArgumentException("Customer Name must not be empty");
        }

        this.orderID = orderID;
        this.customerName = customerName;
        this.status=OrderStatus.PENDING;
    }

    public String getOrderID() {
        return orderID;
    }

    public String getCustomerName() {
        return customerName;
    }

    public List<OrderItem> getItem() {
        return List.copyOf(items);
    }

    public OrderStatus getStatus() {
        return status;
    }

    public PaymentMethod getPaymentMethodName() {
        return paymentMethodName;
    }

    public double getPaymentFee() {
        return paymentFee;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    public OrderItem addItem(Product product, int quantity) {
        if ((!(status.canMoveTo(OrderStatus.PENDING) || status.canMoveTo(OrderStatus.CANCELLED)))) {
            throw new IllegalStateException("Cannot move order " + orderID + "from" + status);
        }
        if (!status.equals(OrderStatus.PENDING)) {
            throw new IllegalStateException("Items can only be changed while the order is PENDING. Current status: " + status);
        }
        if (product == null) {
            throw new IllegalArgumentException("Product must not be Null");
        }
        if (quantity <= 0 || quantity > 50) {
            throw new IllegalArgumentException("quantity must be between 1 and 50");
        }
        for (OrderItem orderItem : items) {
            if (orderItem.getProduct().getId().equals(product.getId())) {
                orderItem.increaseQuantity(quantity);
                System.out.println(orderItem.getProduct().getId() + " is updated");
                System.out.println("Added "+quantity+" x "+product.getName()+" to "+orderID+". Now : Quantity "+orderItem.getQuantity()+" line total "+String.format("%.2f", orderItem.getTotal()));

                return orderItem;
            }
        }

        OrderItem item = new OrderItem(product, quantity);
        items.add(item);
        System.out.println("Added "+quantity+" x "+product.getName()+" to "+orderID+". Now : Quantity "+quantity+" line total "+String.format("%.2f", item.getTotal()));

        return item;
    }

    public void removeItem(String productID) {
        if (!status.equals(OrderStatus.PENDING)) {
            throw new IllegalStateException("The Order must be Pending");
        }
        if (productID==null){throw new IllegalArgumentException("Product "+productID+" is not in Order "+orderID);}
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getProduct().getId().equalsIgnoreCase(productID)) {

                items.remove(i);
                System.out.println("Removed "+productID+" from order "+orderID+". New total : "+String.format("%.2f", calculateTotal()));
                return;
            }
        }
        throw new IllegalArgumentException("Product " + productID + "is not in order " + orderID);
    }

    public double calculateTotal() {
        double total = 0;
        for (OrderItem item : items) {
            total += item.getTotal();
        }
        return total;
    }

    public boolean pay(PaymentMethod method) {
        if (method == null) {
            throw new IllegalArgumentException("must not be null");
        }
        if (!status.equals(OrderStatus.PENDING)) {
            throw new IllegalStateException("Order Status must be Pending");
        }
        if (items.isEmpty()) {
            throw new IllegalArgumentException("can not pay for an empty order");
        }

        double total = calculateTotal();
        double totalFee = method.calculateFee(total);
        if (!method.pay(total + totalFee)) {
            return false;
        }
        paymentMethodName = method;
        paymentFee = totalFee;
        amountPaid = total + totalFee;
        status = OrderStatus.PAID;
        return true;
    }
    public void ship(){
        if (!status.canMoveTo(OrderStatus.SHIPPED)){
            throw new IllegalStateException("Can not move order "+orderID+" from "+status+ " to Shipped");
        }
        status=OrderStatus.SHIPPED;
    }
    public void deliver(){
        if (!status.canMoveTo(OrderStatus.DELIVERED)){
            throw new IllegalStateException("Can not move order "+orderID+" from "+status+ " to Delivered");
        }
        status=OrderStatus.DELIVERED;
    }
    public double cancel(){
        if(!status.canMoveTo(OrderStatus.CANCELLED)){
            throw new IllegalStateException("Can not move order "+orderID+" from "+status+ " to Canceled");
        }
        OrderStatus pastStatus=status;
        status=OrderStatus.CANCELLED;

        if (pastStatus.equals(OrderStatus.PENDING)){
            return 0.0;
        }
        return calculateTotal();
    }

}
