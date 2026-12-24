package services;

import products.BulkProduct;
import products.FragileProduct;
import products.Product;
import products.RegularProduct;

import java.util.ArrayList;
import java.util.List;

public class Store {
    private List<Product> catalog=new ArrayList<>();
    private List<Order> orders = new ArrayList<>();
    private int nextOrderNumber=1001;

    public Store() {
        catalog.add(new RegularProduct("P1", "Wireless Mouse", 350));
        catalog.add(new BulkProduct("P2", "USB-C Cable", 120, 5, 10));
        catalog.add(new FragileProduct("P3", "Glass Vase", 480, 30));
        catalog.add(new BulkProduct("P4", "Notebook A5", 45, 10, 15));
        catalog.add(new RegularProduct("P5", "Desk Lamp", 900));
        catalog.add(new FragileProduct("P6", "Ceramic Mug Set", 260, 20));


    }

    public List<Product> getCatalog() {
        return this.catalog;
    }

    public Product findProduct(String productID) {
        Product matchingProduct = null;
        for (Product product : catalog) {
            if (productID.strip().equalsIgnoreCase(product.getId())) {
                matchingProduct = product;
                return matchingProduct;
            }

        }

            throw new IllegalArgumentException("Product not found : " + productID);
    }

    public Order createOrder(String costumerName) {
        String id = "ORD-" + nextOrderNumber;
        Order order = new Order(id, costumerName);
        orders.add(order);
        System.out.println("Order : " + id + " created for "+costumerName+". Status : "+order.getStatus());
        nextOrderNumber++;
        return order;

    }

    public Order findOrder(String orderID) {
        Order matchingOrder = null;
        for (Order order : orders) {
            if (orderID.strip().equalsIgnoreCase(order.getOrderId())) {
                matchingOrder = order;
                return matchingOrder;

            }

        }
        throw new IllegalArgumentException("Order not found : " + orderID);


    }

    public List<Order> getAllOrders() {
        return List.copyOf(this.orders);
    }
}
