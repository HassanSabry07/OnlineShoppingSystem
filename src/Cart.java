import java.util.ArrayList;

public class Cart {

    private ArrayList<Product> cartItems = new ArrayList<>();

    public void addToCart(Product product) {
        cartItems.add(product);
        System.out.println("  '" + product.getProductName() + "' added to cart.");
    }

    public void removeFromCart(String name) {
        boolean found = false;
        for (int i = 0; i < cartItems.size(); i++) {
            if (cartItems.get(i).getProductName().equalsIgnoreCase(name)) {
                cartItems.remove(i);
                System.out.println("  '" + name + "' removed from cart.");
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("  Product not found in cart.");
        }
    }

    public void viewCart() {
        if (cartItems.isEmpty()) {
            System.out.println("  Cart is empty.");
            return;
        }
        System.out.println("  ----------------------------------------");
        for (Product p : cartItems) {
            System.out.printf("  %-20s  $%.2f%n", p.getProductName(), p.getPrice());
        }
        System.out.println("  ----------------------------------------");
        System.out.printf("  Total: $%.2f%n", calculateTotal());
    }

    public double calculateTotal() {
        double total = 0;
        for (Product p : cartItems) {
            total += p.getPrice();
        }
        return total;
    }

    public ArrayList<Product> getCartItems() {
        return cartItems;
    }

    public void clearCart() {
        cartItems.clear();
    }

    public boolean isEmpty() {
        return cartItems.isEmpty();
    }
}
