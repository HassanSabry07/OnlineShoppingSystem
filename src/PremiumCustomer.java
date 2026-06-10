public class PremiumCustomer extends Customer {

    private static final double DISCOUNT_RATE = 0.15; // 15%

    public PremiumCustomer(int customerId, String customerName, double balance) {
        super(customerId, customerName, balance);
    }

    @Override
    public double calculateDiscount(double total) {
        double discount = total * DISCOUNT_RATE;
        System.out.println("  Premium Customer Discount (15%): -$" + String.format("%.2f", discount));
        return discount;
    }
}
