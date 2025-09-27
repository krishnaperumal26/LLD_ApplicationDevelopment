package org.drive.SuperMarketBilling;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class OnlineShopping {
    private Map<String, User> users;
    private Map<String, Cart> carts;
    private InventoryService inventoryService;
    private OrderService orderService;
    private Scanner scanner;
    private User currentUser;

    public OnlineShopping() {
        this.users = new HashMap<>();
        this.carts = new HashMap<>();
        this.inventoryService = new InventoryService();
        this.orderService = new OrderService(inventoryService);
        this.scanner = new Scanner(System.in);
        this.currentUser = null;
    }

    public void start() {
        while (true) {
            if (currentUser == null) {
                showLoginMenu();
            } else if (currentUser.getRole().equals("seller")) {
                showSellerMenu();
            } else {
                showBuyerMenu();
            }
        }
    }

    private void showLoginMenu() {
        System.out.println("\n=== Welcome to Online Shopping ===");
        System.out.println("1. Login");
        System.out.println("2. Register");
        System.out.println("3. Exit");
        System.out.print("Choose an option: ");

        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        switch (choice) {
            case 1:
                login();
                break;
            case 2:
                register();
                break;
            case 3:
                System.out.println("Thank you for using Online Shopping!");
                System.exit(0);
            default:
                System.out.println("Invalid option!");
        }
    }

    private void showSellerMenu() {
        System.out.println("\n=== Seller Menu ===");
        System.out.println("1. Add Item");
        System.out.println("2. Update Item");
        System.out.println("3. View Inventory");
        System.out.println("4. Logout");
        System.out.print("Choose an option: ");

        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        switch (choice) {
            case 1:
                addItem();
                break;
            case 2:
                updateItem();
                break;
            case 3:
                viewInventory();
                break;
            case 4:
                logout();
                break;
            default:
                System.out.println("Invalid option!");
        }
    }

    private void showBuyerMenu() {
        System.out.println("\n=== Buyer Menu ===");
        System.out.println("1. View Products");
        System.out.println("2. Add to Cart");
        System.out.println("3. View Cart");
        System.out.println("4. Checkout");
        System.out.println("5. View Orders");
        System.out.println("6. Logout");
        System.out.print("Choose an option: ");

        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        switch (choice) {
            case 1:
                viewInventory();
                break;
            case 2:
                addToCart();
                break;
            case 3:
                viewCart();
                break;
            case 4:
                checkout();
                break;
            case 5:
                viewOrders();
                break;
            case 6:
                logout();
                break;
            default:
                System.out.println("Invalid option!");
        }
    }

    private void register() {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();

        if (users.containsKey(username)) {
            System.out.println("Username already exists!");
            return;
        }

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        if (!User.isValidPassword(password)) {
            System.out.println("Invalid password! Password must be at least 8 characters long and contain at least one number, one uppercase letter, one lowercase letter, and one special character.");
            return;
        }

        System.out.print("Enter role (buyer/seller): ");
        String role = scanner.nextLine().toLowerCase();

        if (!role.equals("buyer") && !role.equals("seller")) {
            System.out.println("Invalid role!");
            return;
        }

        User user = new User(username, password, role);
        users.put(username, user);
        System.out.println("Registration successful!");
    }

    private void login() {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        User user = users.get(username);
        if (user != null && user.validatePassword(password)) {
            currentUser = user;
            currentUser.setLoggedIn(true);
            System.out.println("Login successful!");
        } else {
            System.out.println("Invalid username or password!");
        }
    }

    private void logout() {
        if (currentUser != null) {
            currentUser.setLoggedIn(false);
            currentUser = null;
            System.out.println("Logged out successfully!");
        }
    }

    private void addItem() {
        System.out.print("Enter product ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter product name: ");
        String name = scanner.nextLine();
        System.out.print("Enter price: ");
        double price = scanner.nextDouble();
        System.out.print("Enter quantity: ");
        int quantity = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        Product product = new Product(id, name, price, quantity, currentUser.getUsername());
        if (inventoryService.addItem(product)) {
            System.out.println("Product added successfully!");
        } else {
            System.out.println("Product ID already exists!");
        }
    }

    private void updateItem() {
        System.out.print("Enter product ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter new price: ");
        double price = scanner.nextDouble();
        System.out.print("Enter new quantity: ");
        int quantity = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        if (inventoryService.updateItem(id, price, quantity)) {
            System.out.println("Product updated successfully!");
        } else {
            System.out.println("Product not found!");
        }
    }

    private void viewInventory() {
        List<Product> products = inventoryService.listInventory();
        if (products.isEmpty()) {
            System.out.println("No products available!");
            return;
        }

        System.out.println("\nAvailable Products:");
        for (Product product : products) {
            System.out.println(product);
        }
    }

    private void addToCart() {
        System.out.print("Enter product ID: ");
        String productId = scanner.nextLine();
        System.out.print("Enter quantity: ");
        int quantity = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        Product product = inventoryService.getProduct(productId);
        if (product == null) {
            System.out.println("Product not found!");
            return;
        }

        Cart cart = carts.computeIfAbsent(currentUser.getUsername(), k -> new Cart(k));
        if (cart.addItem(product, quantity)) {
            System.out.println("Product added to cart!");
        } else {
            System.out.println("Insufficient stock!");
        }
    }

    private void viewCart() {
        Cart cart = carts.get(currentUser.getUsername());
        if (cart == null || cart.getItems().isEmpty()) {
            System.out.println("Cart is empty!");
            return;
        }

        System.out.println("\nYour Cart:");
        for (Map.Entry<String, Integer> item : cart.getItems().entrySet()) {
            Product product = inventoryService.getProduct(item.getKey());
            System.out.printf("%s - Quantity: %d - Total: $%.2f%n",
                    product.getName(), item.getValue(), product.getPrice() * item.getValue());
        }
        System.out.printf("Total Amount: $%.2f%n", cart.getTotalAmount());
    }

    private void checkout() {
        Cart cart = carts.get(currentUser.getUsername());
        if (cart == null || cart.getItems().isEmpty()) {
            System.out.println("Cart is empty!");
            return;
        }

        System.out.printf("Total Amount: $%.2f%n", cart.getTotalAmount());
        System.out.print("Enter payment amount: ");
        double payment = scanner.nextDouble();
        scanner.nextLine(); // Consume newline

        String orderId = orderService.placeOrder(cart);
        if (orderId != null && orderService.processPayment(orderId, payment)) {
            System.out.println("Order placed successfully!");
            System.out.println("Order ID: " + orderId);
            cart.clearCart();
        } else {
            System.out.println("Order failed! Please check your cart and payment amount.");
        }
    }

    private void viewOrders() {
        List<Order> orders = orderService.getUserOrders(currentUser.getUsername());
        if (orders.isEmpty()) {
            System.out.println("No orders found!");
            return;
        }

        System.out.println("\nYour Orders:");
        for (Order order : orders) {
            System.out.printf("Order ID: %s - Total: $%.2f - Status: %s%n",
                    order.getOrderId(), order.getTotalAmount(), order.isPaid() ? "Paid" : "Pending");
        }
    }

    public static void main(String[] args) {
        OnlineShopping shop = new OnlineShopping();
        shop.start();
    }
} 