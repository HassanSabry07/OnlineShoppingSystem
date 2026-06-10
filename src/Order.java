import java.util.ArrayList;

public class Order {

    private static int orderCounter = 1;

    private int orderId;
    private String customerName;
    private ArrayList<Product> items;
    private double totalAmount;
    private double discount;
    private double finalAmount;

    public Order(String customerName, ArrayList<Product> items,
                 double totalAmount, double discount) {
        this.orderId      = orderCounter++;
        this.customerName = customerName;
        this.items        = new ArrayList<>(items);
        this.totalAmount  = totalAmount;
        this.discount     = discount;
        this.finalAmount  = totalAmount - discount;
    }

    public void displayInvoice() {
        System.out.println("  ========== INVOICE ===========");
        System.out.println("  Order ID     : #" + orderId);
        System.out.println("  Customer     : " + customerName);
        System.out.println("  ------------------------------");
        for (Product p : items) {
            System.out.printf("  %-18s $%.2f%n", p.getProductName(), p.getPrice());
        }
        System.out.println("  ------------------------------");
        System.out.printf("  Subtotal     : $%.2f%n", totalAmount);
        System.out.printf("  Discount     : -$%.2f%n", discount);
        System.out.printf("  TOTAL PAID   : $%.2f%n", finalAmount);
        System.out.println("  ==============================");
    }

    public int getOrderId() { return orderId; }
}
