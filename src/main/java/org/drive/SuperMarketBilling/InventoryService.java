package org.drive.SuperMarketBilling;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InventoryService {
    private Map<String, Product> products;

    public InventoryService() {
        this.products = new HashMap<>();
    }

    public boolean addItem(Product product) {
        if (!products.containsKey(product.getId())) {
            products.put(product.getId(), product);
            return true;
        }
        return false;
    }

    public boolean updateItem(String productId, double price, int quantity) {
        if (products.containsKey(productId)) {
            Product product = products.get(productId);
            product.setPrice(price);
            product.setQuantity(quantity);
            return true;
        }
        return false;
    }

    public Product getProduct(String productId) {
        return products.get(productId);
    }

    public List<Product> listInventory() {
        return new ArrayList<>(products.values());
    }

    public boolean updateQuantity(String productId, int amount) {
        if (products.containsKey(productId)) {
            //return true if quantity is positive
            return products.get(productId).updateQuantity(amount);
        }
        return false;
    }
} 