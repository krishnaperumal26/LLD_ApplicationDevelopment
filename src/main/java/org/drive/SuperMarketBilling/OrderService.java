package org.drive.SuperMarketBilling;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class OrderService {
    private Map<String, Order> orders;
    private InventoryService inventoryService;

    public OrderService(InventoryService inventoryService) {
        this.orders = new HashMap<>();
        this.inventoryService = inventoryService;
    }

    public String placeOrder(Cart cart) {
        // Validate inventory
        //return null if inventory is not enough
        //String = Product ID ,Integer = Quantity requested
        for (Map.Entry<String, Integer> item : cart.getItems().entrySet()) {
            //check
            Product product = inventoryService.getProduct(item.getKey());
            //product missing OR insufficient quantity
            if (product == null || product.getQuantity() < item.getValue()) {
                return null;
            }
        }

        // Create order
        String orderId = UUID.randomUUID().toString();
        Order order = new Order(orderId, cart.getUserId(), cart.getItems(), cart.getTotalAmount());
        orders.put(orderId, order);

        // Update inventory
        for (Map.Entry<String, Integer> item : cart.getItems().entrySet()) {
            inventoryService.updateQuantity(item.getKey(), -item.getValue());
        }

        return orderId;
    }

    public boolean processPayment(String orderId, double amount) {
        Order order = orders.get(orderId);
        if (order != null && !order.isPaid() && amount >= order.getTotalAmount()) {
            order.setPaid(true);
            return true;
        }
        return false;
    }

    // Method to retrieve all orders for a specific user
    public List<Order> getUserOrders(String userId) {
        //return all orders for a specific user
        List<Order> userOrders = new ArrayList<>();
        //iterate through all orders
        for (Order order : orders.values()) {
            //check if order is for the specific user
            if (order.getUserId().equals(userId)) {
                //add order to list
                userOrders.add(order);
            }
        }
        return userOrders;
    }
}

class Order {
    private String orderId;
    private String userId;
    private Map<String, Integer> items;
    private double totalAmount;
    private boolean paid;

    public Order(String orderId, String userId, Map<String, Integer> items, double totalAmount) {
        this.orderId = orderId;
        this.userId = userId;
        this.items = new HashMap<>(items);
        this.totalAmount = totalAmount;
        this.paid = false;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getUserId() {
        return userId;
    }

    public Map<String, Integer> getItems() {
        return new HashMap<>(items);
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public boolean isPaid() {
        return paid;
    }

    public void setPaid(boolean paid) {
        this.paid = paid;
    }
} 