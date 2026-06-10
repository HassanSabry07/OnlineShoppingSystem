public class Product {

    private int productId;
    private String productName;
    private double price;
    private int quantity;

    // Constructor
    public Product(int productId, String productName, double price, int quantity) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    // Getters
    public int getProductId()       { return productId; }
    public String getProductName()  { return productName; }
    public double getPrice()        { return price; }
    public int getQuantity()        { return quantity; }

    // Setter
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public void updateQuantity(int amount) {
        this.quantity -= amount;
    }

    public void displayProduct() {
        System.out.printf("  [%d] %-20s | Price: $%.2f | Stock: %d%n",
                productId, productName, price, quantity);
    }
}
