public abstract class Customer {

    private int customerId;
    private String customerName;
    private double balance;

    // Constructor
    public Customer(int customerId, String customerName, double balance) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.balance = balance;
    }

    // Getters
    public int getCustomerId()      { return customerId; }
    public String getCustomerName() { return customerName; }
    public double getBalance()      { return balance; }

    // Setter
    public void setBalance(double balance) { this.balance = balance; }

    public void addBalance(double amount) {
        this.balance += amount;
        System.out.println("  $" + amount + " added. New balance: $" + String.format("%.2f", balance));
    }

    public void displayCustomerInfo() {
        System.out.println("  ID      : " + customerId);
        System.out.println("  Name    : " + customerName);
        System.out.println("  Balance : $" + String.format("%.2f", balance));
        System.out.println("  Type    : " + this.getClass().getSimpleName());
    }

    // Abstract method — each customer type implements its own discount
    public abstract double calculateDiscount(double total);
}
