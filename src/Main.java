import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static ArrayList<Product> products  = new ArrayList<>();
    static ArrayList<Order>   orders    = new ArrayList<>();
    static Scanner            scanner   = new Scanner(System.in);

    // Default customer — can switch between Regular and Premium
    static Customer customer = new RegularCustomer(1, "Hassan Sabry", 2000.00);
    static Cart     cart     = new Cart();

    public static void main(String[] args) {

        // Pre-load some sample products
        products.add(new Product(101, "Laptop",       1200.00, 5));
        products.add(new Product(102, "Smartphone",    800.00, 10));
        products.add(new Product(103, "Headphones",    150.00, 20));
        products.add(new Product(104, "Keyboard",       60.00, 15));
        products.add(new Product(105, "Mouse",          35.00, 25));

        boolean running = true;

        while (running) {
            printMenu();
            int choice = getIntInput("Enter Your Choice: ");

            switch (choice) {

                case 1  -> addProduct();
                case 2  -> displayProducts();
                case 3  -> searchProduct();
                case 4  -> addToCart();
                case 5  -> removeFromCart();
                case 6  -> viewCart();
                case 7  -> purchaseProducts();
                case 8  -> addBalance();
                case 9  -> viewBalance();
                case 10 -> generateInvoice();
                case 11 -> viewOrderHistory();
                case 12 -> customerInfo();
                case 13 -> applyDiscount();
                case 14 -> {
                    System.out.println("\n  Thank you for shopping! Goodbye.");
                    running = false;
                }
                default -> System.out.println("\n  Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }

    // ─────────────── MENU ───────────────
    static void printMenu() {
        System.out.println("\n========== Online Shopping System ==========");
        System.out.println("  1.  Add Product");
        System.out.println("  2.  Display Products");
        System.out.println("  3.  Search Product");
        System.out.println("  4.  Add Product To Cart");
        System.out.println("  5.  Remove Product From Cart");
        System.out.println("  6.  View Cart");
        System.out.println("  7.  Purchase Products");
        System.out.println("  8.  Add Balance");
        System.out.println("  9.  View Balance");
        System.out.println("  10. Generate Invoice");
        System.out.println("  11. View Order History");
        System.out.println("  12. Customer Information");
        System.out.println("  13. Apply Discount");
        System.out.println("  14. Exit");
        System.out.println("============================================");
    }

    // ─────────────── FEATURES ───────────────

    // 1. Add Product
    static void addProduct() {
        System.out.println("\n--- Add Product ---");
        int    id       = getIntInput("Enter Product ID: ");
        String name     = getStringInput("Enter Product Name: ");
        double price    = getDoubleInput("Enter Price: ");
        int    quantity = getIntInput("Enter Quantity: ");

        products.add(new Product(id, name, price, quantity));
        System.out.println("  Product Added Successfully.");
    }

    // 2. Display Products
    static void displayProducts() {
        System.out.println("\n--- Product List ---");
        if (products.isEmpty()) {
            System.out.println("  No products available.");
            return;
        }
        for (Product p : products) {
            p.displayProduct();
        }
    }

    // 3. Search Product
    static void searchProduct() {
        System.out.println("\n--- Search Product ---");
        String keyword = getStringInput("Enter product name to search: ");
        boolean found = false;
        for (Product p : products) {
            if (p.getProductName().equalsIgnoreCase(keyword)) {
                p.displayProduct();
                found = true;
            }
        }
        if (!found) {
            System.out.println("  Product not found.");
        }
    }

    // 4. Add to Cart
    static void addToCart() {
        System.out.println("\n--- Add To Cart ---");
        displayProducts();
        String name = getStringInput("Enter product name to add: ");
        boolean found = false;
        for (Product p : products) {
            if (p.getProductName().equalsIgnoreCase(name)) {
                if (p.getQuantity() > 0) {
                    cart.addToCart(p);
                } else {
                    System.out.println("  Sorry, '" + name + "' is out of stock.");
                }
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("  Product not found.");
        }
    }

    // 5. Remove from Cart
    static void removeFromCart() {
        System.out.println("\n--- Remove From Cart ---");
        String name = getStringInput("Enter product name to remove: ");
        cart.removeFromCart(name);
    }

    // 6. View Cart
    static void viewCart() {
        System.out.println("\n--- Shopping Cart ---");
        cart.viewCart();
    }

    // 7. Purchase
    static void purchaseProducts() {
        System.out.println("\n--- Purchase ---");
        if (cart.isEmpty()) {
            System.out.println("  Your cart is empty.");
            return;
        }

        double total    = cart.calculateTotal();
        double discount = customer.calculateDiscount(total);
        double finalAmt = total - discount;

        System.out.printf("  Total after discount: $%.2f%n", finalAmt);

        if (customer.getBalance() < finalAmt) {
            System.out.println("  Insufficient balance. Please add funds.");
            return;
        }

        // Deduct balance and update stock
        customer.setBalance(customer.getBalance() - finalAmt);
        for (Product p : cart.getCartItems()) {
            p.updateQuantity(1);
        }

        // Create order
        Order order = new Order(customer.getCustomerName(),
                                cart.getCartItems(), total, discount);
        orders.add(order);

        System.out.println("  Purchase Successful! Remaining balance: $"
                + String.format("%.2f", customer.getBalance()));

        cart.clearCart();
    }

    // 8. Add Balance
    static void addBalance() {
        System.out.println("\n--- Add Balance ---");
        double amount = getDoubleInput("Enter amount to add: $");
        customer.addBalance(amount);
    }

    // 9. View Balance
    static void viewBalance() {
        System.out.println("\n--- Balance ---");
        System.out.printf("  Current Balance: $%.2f%n", customer.getBalance());
    }

    // 10. Generate Invoice (last order)
    static void generateInvoice() {
        System.out.println("\n--- Invoice ---");
        if (orders.isEmpty()) {
            System.out.println("  No orders placed yet.");
            return;
        }
        orders.get(orders.size() - 1).displayInvoice();
    }

    // 11. Order History
    static void viewOrderHistory() {
        System.out.println("\n--- Order History ---");
        if (orders.isEmpty()) {
            System.out.println("  No orders found.");
            return;
        }
        for (Order o : orders) {
            o.displayInvoice();
        }
    }

    // 12. Customer Info
    static void customerInfo() {
        System.out.println("\n--- Customer Information ---");
        customer.displayCustomerInfo();
    }

    // 13. Apply Discount (preview)
    static void applyDiscount() {
        System.out.println("\n--- Apply Discount ---");
        if (cart.isEmpty()) {
            System.out.println("  Cart is empty. Add items first.");
            return;
        }
        double total    = cart.calculateTotal();
        double discount = customer.calculateDiscount(total);
        System.out.printf("  Cart Total    : $%.2f%n", total);
        System.out.printf("  After Discount: $%.2f%n", total - discount);
    }

    // ─────────────── HELPERS ───────────────
    static int getIntInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("  Invalid input. " + prompt);
            scanner.next();
        }
        int val = scanner.nextInt();
        scanner.nextLine();
        return val;
    }

    static double getDoubleInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextDouble()) {
            System.out.print("  Invalid input. " + prompt);
            scanner.next();
        }
        double val = scanner.nextDouble();
        scanner.nextLine();
        return val;
    }

    static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
}
