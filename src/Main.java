import enums.OrderStatus;
import payments.CardPayment;
import payments.CashOnDelivery;
import payments.PaymentMethod;
import payments.WalletPayment;
import products.OrderItem;
import products.Product;
import services.Order;
import services.Store;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static Scanner sc = new Scanner(System.in);
    static Store store = new Store();


    public static void printMenu() {
        System.out.println("===== ShopEase Order Manager =====");
        System.out.println("1. View products");
        System.out.println("2. Create new order");
        System.out.println("3. Add product to order");
        System.out.println("4. Remove product from order");
        System.out.println("5. View order details");
        System.out.println("6. Pay for order");
        System.out.println("7. Ship order");
        System.out.println("8. Mark order as delivered");
        System.out.println("9. Cancel order");
        System.out.println("10. View all orders");
        System.out.println("0. Exit");

    }

    public static int readInt(String message, String failureValidationMessage) {
        while (true) {
            System.out.print(message);
            String input = sc.nextLine();
            int actualInput=-1;

            try {
                 actualInput = Integer.parseInt(input);
            }catch (NumberFormatException e){
                System.out.println("Error Please Enter a valid number.");
                continue;
            }




            if (actualInput < 0) {
                System.out.println(failureValidationMessage);

            } else {
                return actualInput;
            }

        }
    }

    public static String readString(String message, String failureValidationMessage) {
        while (true) {
            System.out.print(message);
            String input = sc.nextLine();
            if (input.isBlank()) {
                System.out.println(failureValidationMessage);

            } else {
                return input;
            }
        }
    }

    public static double readDouble(String message, String failureValidationMessage) {
        while (true) {
            System.out.print(message);
            String input = sc.nextLine();
            double actualInput=0;
            try {
                 actualInput = Double.parseDouble(input);
            }catch ( NumberFormatException e){
                System.out.println("Invalid Input please enter Double Number");
            }

            if (actualInput <= 0) {
                System.out.println(failureValidationMessage);

            } else {
                return actualInput;
            }
        }
    }
    public static boolean checkOrderID(String orderID){
        if (store.findOrder(orderID)==null){
            return false;
        }
        return true;
    }
    public static boolean checkProductID(String productID){
        if (store.findProduct(productID)==null){
            return false;
        }
        return true;
    }

    public static void main(String[] args) {


        menuSetUp();



    }

    // ---------menu setup---------
    public static void menuSetUp() {

        int input = -1;
        do {
            try {
                printMenu();
                input = readInt("Choose an option:", "Input must be positive");
                switch (input) {
                    case 0:
                        System.out.println("Goodbye");
                        break;
                    case 1:
                        viewProducts();
                        break;
                    case 2:
                        String customerName = readString("Customer Name :", "Customer Name must not be empty");
                        createNewOrder(customerName);
                        break;
                    case 3:
                        String orderId = readString("Order ID : ", "Order ID Must  not be empty");
                        if (!checkOrderID(orderId)){
                            break;
                        }
                        String productId = readString("Product ID : ", "Product ID Must not be empty");
                        if (!checkProductID(productId)){
                            break;
                        }
                        int quantity = readInt("Quantity : ", "Quantity  Must  be between 1 and 50");

                        addProductToOrder(orderId, productId, quantity);
                        break;
                    case 4:
                        String removedOrderId = readString("Order ID : ", "Order ID Must  not be empty");
                        if (!checkOrderID(removedOrderId)){
                            break;
                        }
                        String removedProductId = readString("Product ID : ", "Product ID Must not be empty");
                        if (!checkProductID(removedProductId)){
                            break;
                        }
                        removeProductFromOrder(removedOrderId, removedProductId);
                        break;
                    case 5:
                        String orderIdDetails = readString("Order ID : ", "Order ID Must  not be empty");
                        if (!checkOrderID(orderIdDetails)){
                            break;
                        }
                        viewOrderDetails(orderIdDetails);
                        break;
                    case 6:
                        String orderIdPayment = readString("Order ID : ", "Order ID Must  not be empty");
                        if (!checkOrderID(orderIdPayment)){
                            break;
                        }
                        payForOrder(orderIdPayment);
                        break;
                    case 7:
                        String orderIdShipped = readString("Order ID : ", "Order ID Must  not be empty");
                        if (!checkOrderID(orderIdShipped)){
                            break;
                        }
                        shipOrder(orderIdShipped);
                        break;
                    case 8:
                        String orderIdDelivered = readString("Order ID : ", "Order ID Must  not be empty");
                        if (!checkOrderID(orderIdDelivered)){
                            break;
                        }
                        markOrderAsDelivered(orderIdDelivered);
                        break;
                    case 9:
                        String orderIdCanceled= readString("Order ID : ", "Order ID Must  not be empty");
                        if (!checkOrderID(orderIdCanceled)){
                            break;
                        }
                        canceled(orderIdCanceled);
                        break;
                    case 10:
                        viewAllOrders();
                        break;
                    default:
                        System.out.println("Invalid Choice ,Try Again...");
                }
            } catch (Exception e) {
                System.out.println("Error : " + e.getMessage());
            }


        } while (input != 0);
    }

    //---------1-View Item Method---------
    public static void viewProducts() {
        List<Product> products = store.getCatalog();
        System.out.println("--- Product Catalog ---");
        System.out.printf("%-5s %-20s %-10s %s%n",
                "ID", "Name", "Price", "Pricing");
        for (Product product : products) {
            System.out.printf("%-5s %-20s %-10.2f %s%n",
                    product.getId(),
                    product.getName(),
                    product.getBasePrice(),
                    product.getPricingNote());

        }
    }

    //---------2-Create New Order Method---------
    public static void createNewOrder(String customerName) {
            store.createOrder(customerName);
    }

    //---------3-Add product to Order---------
    public static void addProductToOrder(String orderID, String productId, int quantity) {
        Order matchingOrders = store.findOrder(orderID);
        Product matchingProduct = store.findProduct(productId);

       OrderItem itemsAdded =matchingOrders.addItem(matchingProduct, quantity);
        System.out.println("Added "+quantity+" x "+matchingProduct.getName()+" to "+orderID+". Now : Quantity "+itemsAdded.getQuantity()+" line total "+String.format("%.2f", itemsAdded.getTotal()));



    }

    //---------4-Remove product from order---------
    public static void removeProductFromOrder(String orderID, String productID) {
        Order matchingOrders = store.findOrder(orderID);
        matchingOrders.removeItem(productID);

    }

    //---------5-View order details---------
    public static void viewOrderDetails(String orderID) {
        Order matchingOrders = store.findOrder(orderID);
        List<OrderItem> orderItems = matchingOrders.getItems();

        System.out.println("----------------------------------------------");
        System.out.printf("%-15s %s%n", "Order: "+matchingOrders.getOrderId(), "Customer Name:" + matchingOrders.getCustomerName());
        System.out.println("Status : " + matchingOrders.getStatus().getLabel());
        System.out.println("----------------------------------------------");
        if (orderItems.isEmpty()) {
            System.out.println("No item Yet");

        }else {
        System.out.printf("%-3s %-20s %-8s %s%n", "#", "Product", "Qty", "Line Total");

        for (int i = 0; i < orderItems.size(); i++) {
            System.out.printf("%-3d %-20s %-8s %.2f%n", (i + 1), orderItems.get(i).getProduct().getName(), orderItems.get(i).getQuantity(), orderItems.get(i).getTotal());
        }
        }
        System.out.println("----------------------------------------------");
        System.out.println("Order Total : " + String.format("%.2f", matchingOrders.calculateTotal()));
        if (matchingOrders.getStatus() != OrderStatus.PENDING&&matchingOrders.getStatus() != OrderStatus.CANCELLED) {
            System.out.println("Paid with : " + matchingOrders.getPaymentMethodName().getName());
            System.out.println("Fee : " + String.format("%.2f",matchingOrders.getPaymentFee()) + " | Amount Charged : " + String.format("%.2f",matchingOrders.getAmountPaid()));

        }

    }

    //---------6-Pay for order---------
    public static void payForOrder(String orderID) {
        int chosenPayment = -1;
        Order matchingOrders = store.findOrder(orderID);
        double orderTotal=matchingOrders.calculateTotal();
        System.out.println("Order Total: "+orderTotal);


        boolean flag;
        PaymentMethod paymentMethod = null;
        do {
            flag=true;
            System.out.println("Payment method: 1. Cash on Delivery 2. Card 3. Wallet");
            chosenPayment = readInt("Choose method:", "Input must be positive");
            switch (chosenPayment) {
                case 1:
                    paymentMethod = new CashOnDelivery();
                    break;
                case 2:
                    String cardHolderName = readString("Card holder name : ", "Card holder name must not be empty");
                    String cardNumber = readString("Card Number : ", " Card Number Must be 16 digit");
                    double availableLimit = readDouble("Available Limit : ", "Available Limit Must greater than zero");
                    paymentMethod = new CardPayment(cardHolderName, cardNumber, availableLimit);
                    break;
                case 3:
                    String phoneNumber = readString("Phone Number : ", "Phone Number must not be empty");
                    double balance = readDouble("Balance : ", "Balance Must greater than zero");
                    paymentMethod = new WalletPayment(phoneNumber, balance);
                    break;
                default:
                    System.out.println("Invalid Input");
                    flag=false;
            }
        } while (!flag);
        if (matchingOrders.pay(paymentMethod)) {

            System.out.println("Payment successful with " + paymentMethod.getName());
            System.out.println("Order total : " + String.format("%.2f",orderTotal )+ " | Fee : " + String.format("%.2f",matchingOrders.getPaymentFee()) + " | Amount Charged : " + String.format("%.2f",matchingOrders.getAmountPaid()));
            System.out.println("Order : " + orderID + " is now : " + matchingOrders.getStatus());
        } else {
            System.out.println("Payment Declined by " + paymentMethod.getName() + ". Order " + orderID + " is still " + matchingOrders.getStatus());
        }

    }

    //---------7-Ship order---------
    public static void shipOrder(String orderID) {
        Order matchingOrder = store.findOrder(orderID);

        matchingOrder.ship();
        System.out.println("Order " + orderID + " is now " + matchingOrder.getStatus());
    }

    //---------8-Mark order as delivered---------
    public static void markOrderAsDelivered(String orderID) {
        Order matchingOrder = store.findOrder(orderID);
        matchingOrder.deliver();
        System.out.println("Order " + orderID + " is now " + matchingOrder.getStatus());
    }
    //---------9-Cancel order---------
    public static void canceled(String orderID) {
        Order matchingOrder = store.findOrder(orderID);
        double refund =matchingOrder.cancel();
        System.out.println("Order " + orderID + " is now " + matchingOrder.getStatus());
        if (refund>0){
            System.out.println("Refund : "+matchingOrder.calculateTotal()+" ( the payment fee of "+matchingOrder.getPaymentFee()+" is not refunded)");
        }

    }
    //---------10-View all orders---------
    public static void viewAllOrders(){
        List<Order>orders=store.getAllOrders();
        if (orders.isEmpty()){
            System.out.println("Error : No Orders Yet");
            return;
        }

        System.out.println("--- All Orders ---");
        System.out.printf("%-10s %-10s %-10s %-10s %s%n","Order ID","Customer","Lines","Total","Status");
        for (Order order:orders){
            System.out.printf("%-10s %-10s %-10s %-10s %s%n",order.getOrderId(),order.getCustomerName(),(orders.indexOf(order)+1),String.format("%.2f",order.calculateTotal()),order.getStatus());
        }

    }

    }
